import json,math
from http.server import BaseHTTPRequestHandler
def glide(speed=80,altitude=2200,pitch=.08):
 rho=1.225*math.exp(-max(0,altitude)/8500);cl=max(.12,min(1.65,.72+pitch*2.8));cd=.12+cl*cl*.075;lift=.5*rho*speed*speed*1.8*cl;drag=.5*rho*speed*speed*1.8*cd
 return {'density':rho,'lift':lift,'drag':drag,'glide_ratio':lift/max(drag,1)}
class handler(BaseHTTPRequestHandler):
 def do_GET(self):
  body=json.dumps({'ok':True,'service':'apex-ridge-telemetry','version':'1.0.0','sample':glide()}).encode();self.send_response(200);self.send_header('Content-Type','application/json');self.send_header('Content-Length',str(len(body)));self.end_headers();self.wfile.write(body)
 def do_POST(self):
  try:
   data=json.loads(self.rfile.read(min(int(self.headers.get('Content-Length',0)),65536)) or b'{}');score=max(0,min(int(data.get('score',0)),10000000));body=json.dumps({'accepted':True,'score':score,'status':'LOCAL_DEMO'}).encode();self.send_response(200)
  except Exception: body=b'{"accepted":false}';self.send_response(400)
  self.send_header('Content-Type','application/json');self.send_header('Content-Length',str(len(body)));self.end_headers();self.wfile.write(body)
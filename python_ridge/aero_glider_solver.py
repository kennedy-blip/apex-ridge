import math
def solve(speed_mps,altitude_m,pitch_rad=.08,area_m2=1.8):
 rho=1.225*math.exp(-max(0,altitude_m)/8500);cl=max(.12,min(1.65,.72+pitch_rad*2.8));cd=.12+cl*cl*.075;lift=.5*rho*speed_mps**2*area_m2*cl;drag=.5*rho*speed_mps**2*area_m2*cd
 return {'density':rho,'lift_n':lift,'drag_n':drag,'glide_ratio':lift/max(drag,1)}
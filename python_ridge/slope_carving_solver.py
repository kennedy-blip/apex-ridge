import math
def turn_radius(sidecut_m=8.5,edge_deg=38,slope_deg=24): return max(2,sidecut_m/max(.08,math.cos(math.radians(edge_deg)))*math.cos(math.radians(slope_deg)))
def suspension_force(displacement_m,velocity_mps,spring_n_m=18000,damper_ns_m=1900): return spring_n_m*displacement_m+damper_ns_m*velocity_mps
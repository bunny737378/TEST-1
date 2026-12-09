package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yj0 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Map t;

    public /* synthetic */ yj0(Map map, byte b) {
        this.q = b;
        this.t = map;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        Map map = this.t;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                return (String) jk8.R(str, map);
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                return Boolean.valueOf(map.containsKey(str2));
            case 2:
                String str3 = (String) obj;
                str3.getClass();
                return Boolean.valueOf(map.containsKey(str3));
            case 3:
                s6 s6Var = (s6) obj;
                s6Var.getClass();
                Integer num = (Integer) map.get(s6Var);
                int iIntValue = num != null ? num.intValue() : 0;
                int iNumberOfLeadingZeros = 31 - Integer.numberOfLeadingZeros((iIntValue >= 0 ? iIntValue : 0) + 1);
                jn4.y(36);
                String string = Integer.toString(iNumberOfLeadingZeros, 36);
                string.getClass();
                return string;
            case 4:
                Integer num2 = (Integer) obj;
                num2.getClass();
                u4h u4hVar = (u4h) map.get(num2);
                if (u4hVar != null) {
                    return new ysf(d26.P(u4hVar.c));
                }
                return null;
            case 5:
                yjh yjhVar = (yjh) obj;
                yjhVar.getClass();
                return wj7.W(yjhVar, map);
            case 6:
                inh inhVar = (inh) obj;
                inhVar.getClass();
                return wj7.g0(inhVar, map);
            case 7:
                de6 de6Var = (de6) obj;
                return de6Var == de6.u ? ql2.D1(rl2.u0(map.values())) : (Set) jk8.R(de6Var, map);
            case 8:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.e("list", "filter_type", false);
                kadVar.e("preview", "extended", false);
                kad.f(kadVar, map);
                return woi.a;
            case 9:
                vtg vtgVar = (vtg) obj;
                vtgVar.getClass();
                return (Long) map.get(Long.valueOf(vtgVar.g()));
            default:
                vtg vtgVar2 = (vtg) obj;
                vtgVar2.getClass();
                return (Long) map.get(Long.valueOf(vtgVar2.g()));
        }
    }
}

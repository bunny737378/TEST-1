package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a4e {
    public static String a(vtg vtgVar) {
        String strN;
        vtgVar.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(vtgVar.l().name());
        sb.append(':');
        sb.append(vtgVar.b());
        if (vtgVar.l() == rmg.U || vtgVar.l() == rmg.V) {
            sb.append(':');
            sb.append(vtgVar.j().name());
        }
        Integer numQ = vtgVar.q();
        if (numQ != null) {
            int iIntValue = numQ.intValue();
            sb.append(':');
            sb.append(iIntValue);
        }
        Integer numE = vtgVar.e();
        if (numE != null) {
            int iIntValue2 = numE.intValue();
            sb.append(':');
            sb.append(iIntValue2);
        }
        String strF = vtgVar.f();
        if (strF != null) {
            sb.append(':');
            sb.append(strF);
        }
        String strR = vtgVar.r();
        if (strR != null) {
            sb.append(':');
            sb.append(xcg.x1(10, strR));
        }
        if (vtgVar.l() == rmg.x && (strN = vtgVar.n()) != null) {
            sb.append(':');
            sb.append(strN);
        }
        return sb.toString();
    }
}

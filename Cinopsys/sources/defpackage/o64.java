package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o64 {
    public static final String a = df8.g("DiagnosticsWrkr");

    public static final String a(sck sckVar, idk idkVar, ovg ovgVar, List list) {
        StringBuilder sb = new StringBuilder("\n Id \t Class Name\t Job Id\t State\t Unique Name\t Tags\t");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bdk bdkVar = (bdk) it.next();
            bck bckVarF = ual.F(bdkVar);
            String str = bdkVar.a;
            ovgVar.getClass();
            String str2 = bckVarF.a;
            int i = bckVarF.b;
            str2.getClass();
            mvg mvgVar = (mvg) bki.P(ovgVar.a, true, false, new nvg((Object) str2, i, (byte) 0));
            Integer numValueOf = mvgVar != null ? Integer.valueOf(mvgVar.c) : null;
            sckVar.getClass();
            str.getClass();
            String strR0 = ql2.R0((List) bki.P(sckVar.a, true, false, new arj(str, (byte) 5)), ",", null, null, null, 62);
            idkVar.getClass();
            String strR1 = ql2.R0((List) bki.P(idkVar.a, true, false, new e60(str, (byte) 20)), ",", null, null, null, 62);
            String str3 = bdkVar.c;
            String strName = bdkVar.b.name();
            StringBuilder sbT = tb2.t("\n", str, "\t ", str3, "\t ");
            fk2.v(numValueOf, "\t ", strName, "\t ", sbT);
            sb.append(cg5.r(sbT, strR0, "\t ", strR1, "\t"));
        }
        return sb.toString();
    }
}

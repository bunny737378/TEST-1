package defpackage;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class i7j implements Comparator {
    public final /* synthetic */ byte q;

    public /* synthetic */ i7j(byte b) {
        this.q = b;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0100  */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str = "";
        switch (this.q) {
            case 0:
                Integer num = 0;
                Integer numG = ((j7j) obj2).g();
                if (numG == null) {
                    numG = num;
                }
                Integer numG2 = ((j7j) obj).g();
                return numG.compareTo(numG2 != null ? numG2 : 0);
            case 1:
                j7j j7jVar = (j7j) obj2;
                String strH = j7jVar.h();
                if (strH == null && (strH = j7jVar.b()) == null && (strH = j7jVar.e()) == null) {
                    strH = "";
                }
                j7j j7jVar2 = (j7j) obj;
                String strH2 = j7jVar2.h();
                if (strH2 == null && (strH2 = j7jVar2.b()) == null) {
                    String strE = j7jVar2.e();
                    if (strE != null) {
                        str = strE;
                    }
                } else {
                    str = strH2;
                }
                return strH.compareTo(str);
            case 2:
                String strI = ((j7j) obj2).i();
                if (strI != null) {
                    gu3 gu3Var = gu3.a;
                    if (gu3.s(strI)) {
                        strI = null;
                    }
                    if (strI == null) {
                        strI = "";
                    }
                } else {
                    strI = "";
                }
                String strI2 = ((j7j) obj).i();
                if (strI2 != null) {
                    gu3 gu3Var2 = gu3.a;
                    String str2 = gu3.s(strI2) ? null : strI2;
                    if (str2 != null) {
                        str = str2;
                    }
                }
                return strI.compareTo(str);
            case 3:
                return Integer.valueOf(((j7j) obj2).a()).compareTo(Integer.valueOf(((j7j) obj).a()));
            case 4:
                return Integer.valueOf(((j7j) obj2).f()).compareTo(Integer.valueOf(((j7j) obj).f()));
            case 5:
                return v76.z(((lzj) obj).d, ((lzj) obj2).d);
            case 6:
                return v76.z(((ev1) obj).m, ((ev1) obj2).m);
            case 7:
                return v76.z(((cw1) obj).i, ((cw1) obj2).i);
            case 8:
                gu3 gu3Var3 = gu3.a;
                Long lK = gu3.K(((kmj) obj).t);
                Long lValueOf = Long.valueOf(lK != null ? lK.longValue() : Long.MAX_VALUE);
                Long lK2 = gu3.K(((kmj) obj2).t);
                return lValueOf.compareTo(Long.valueOf(lK2 != null ? lK2.longValue() : Long.MAX_VALUE));
            case 9:
                Integer num2 = ((zgj) obj).f;
                Integer numValueOf = Integer.valueOf(num2 != null ? num2.intValue() : Integer.MAX_VALUE);
                Integer num3 = ((zgj) obj2).f;
                return numValueOf.compareTo(Integer.valueOf(num3 != null ? num3.intValue() : Integer.MAX_VALUE));
            case 10:
                return v76.z(((lij) obj).g, ((lij) obj2).g);
            case 11:
                return v76.z(((lij) obj).g, ((lij) obj2).g);
            case 12:
                return v76.z(((fhk) obj).a, ((fhk) obj2).a);
            default:
                return ((Scope) obj).t.compareTo(((Scope) obj2).t);
        }
    }
}

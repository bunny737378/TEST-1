package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.net.Uri;
import com.cinopsys.movieshows.MainActivity;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ik5 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ik5(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // defpackage.et5
    public final Object b() throws FileNotFoundException {
        byte b = this.q;
        byte b2 = 2;
        ?? next = 0;
        woi woiVar = woi.a;
        Object obj = this.u;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                ((o1d) obj2).q = bki.p((jk5) obj, bib.a);
                return woiVar;
            case 1:
                ((o1d) obj2).q = ((lk5) obj).v1();
                return woiVar;
            case 2:
                ((o1d) obj2).q = bki.p((rk5) obj, bib.a);
                return woiVar;
            case 3:
                ((gt5) obj2).j((um5) obj);
                return woiVar;
            case 4:
                ((gt5) obj2).j(((n85) obj).a);
                return woiVar;
            case 5:
                i53.A((hc3) obj2, null, null, new l26((yqd) obj, next, (byte) 0), 3);
                return woiVar;
            case 6:
                ((gf6) obj2).d((rr9) obj);
                return woiVar;
            case 7:
                ((gt5) obj2).j((ka4) obj);
                return woiVar;
            case 8:
                i53.A((hc3) obj2, null, null, new l26((z7) obj, next, b2), 3);
                return woiVar;
            case 9:
                qx3 qx3Var = (qx3) obj;
                wn7 wn7VarH = ((do7) obj2).h();
                int i = (wn7VarH.o + wn7VarH.p) / 2;
                Iterator it = wn7VarH.n.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        xn7 xn7Var = (xn7) next;
                        int iAbs = Math.abs(((xn7Var.p / 2) + xn7Var.o) - i);
                        do {
                            Object next2 = it.next();
                            xn7 xn7Var2 = (xn7) next2;
                            int iAbs2 = Math.abs(((xn7Var2.p / 2) + xn7Var2.o) - i);
                            next = next;
                            if (iAbs > iAbs2) {
                                next = next2;
                                iAbs = iAbs2;
                            }
                        } while (it.hasNext());
                    }
                }
                xn7 xn7Var3 = (xn7) next;
                return Integer.valueOf(xn7Var3 != null ? xn7Var3.a : ((c4b) qx3Var.e.u).h());
            case 10:
                yz yzVar = (yz) obj;
                float f = 0.0f;
                if (((Number) ((yz) obj2).d()).floatValue() <= 1.0f) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (((rma) yzVar.d()).a & 4294967295L));
                    if (fIntBitsToFloat >= 0.0f) {
                        f = fIntBitsToFloat;
                    }
                }
                return Float.valueOf(f);
            case 11:
                ((gt5) obj2).j((yv6) obj);
                return woiVar;
            case 12:
                ((gt5) obj2).j(((u07) obj).a);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                i53.A((hc3) obj2, null, null, new l26((qx3) obj, next, (byte) 4), 3);
                return woiVar;
            case 14:
                fp7 fp7Var = (fp7) obj;
                oo7 oo7Var = (oo7) ((m14) obj2).getValue();
                return new po7(fp7Var, oo7Var, new px6((u47) ((qm7) fp7Var.c.h).getValue(), oo7Var));
            case 15:
                ((e4a) obj).setValue(Boolean.FALSE);
                ((gl) obj2).e(ek.a);
                return woiVar;
            case 16:
                ez1.P((Context) obj2, ((sv7) obj).c);
                return woiVar;
            case 17:
                ((gt5) obj2).j((z68) obj);
                return woiVar;
            case 18:
                ((gt5) obj2).j((c18) obj);
                return woiVar;
            case 19:
                ((d28) obj2).q(new gx7(((Integer) obj).intValue()));
                return woiVar;
            case 20:
                ((d28) obj2).q(new my7(!((d18) ((e4a) obj).getValue()).q));
                return woiVar;
            case 21:
                InputStream inputStreamOpenInputStream = ((s98) obj2).b.getContentResolver().openInputStream((Uri) obj);
                if (inputStreamOpenInputStream != null) {
                    return s06.r0(inputStreamOpenInputStream);
                }
                ds.r("Could not open input stream");
                return null;
            case 22:
                ti8 ti8Var = (ti8) obj2;
                e4a e4aVar = (e4a) obj;
                int i2 = MainActivity.M0;
                try {
                    ti8Var.P(null, null);
                    break;
                } catch (ActivityNotFoundException unused) {
                    e4aVar.setValue(Boolean.TRUE);
                }
                return woiVar;
            case 23:
                int i3 = MainActivity.M0;
                Boolean bool = Boolean.FALSE;
                ((e4a) obj).setValue(bool);
                f41 f41Var = ((MainActivity) obj2).y0;
                if (f41Var == null) {
                    e77.X("backupFolderPromptManager");
                    throw null;
                }
                n5g n5gVar = f41Var.h;
                n5gVar.getClass();
                n5gVar.n(null, bool);
                f41Var.g.b(oo.a);
                i53.A(f41Var.b, null, null, new k6((Object) f41Var, (ja3) next, (byte) 9), 3);
                return woiVar;
            case 24:
                MainActivity mainActivity = (MainActivity) obj2;
                wv0 wv0Var = (wv0) obj;
                mainActivity.E0.setValue(null);
                Map map = mainActivity.r0;
                if (map != null) {
                    ez1.P(mainActivity, ((xv0) jk8.R(wv0Var, map)).c());
                    return woiVar;
                }
                e77.X("authControllers");
                throw null;
            case 25:
                m7a m7aVar = (m7a) obj;
                int i4 = MainActivity.M0;
                mgg mggVar = ((MainActivity) obj2).j0;
                if (mggVar == null) {
                    e77.X("supportPromptManager");
                    throw null;
                }
                vc7 vc7Var = ef8.b;
                mggVar.e.n(null, Boolean.FALSE);
                m7aVar.f(new dgg("prompt"));
                return woiVar;
            case 26:
                ((j1d) obj2).q = true;
                ((m69) obj).m(new ctg(cng.v, (nlg) null, (String) null, 0, 0, (String) null, 126));
                return woiVar;
            case 27:
                ((gt5) obj2).j((ne6) obj);
                return woiVar;
            case 28:
                fj3 fj3Var = (fj3) obj2;
                nv9 nv9Var = (nv9) obj;
                String str = nv9Var.a;
                String str2 = nv9Var.b;
                Integer num = nv9Var.c;
                String str3 = nv9Var.e;
                String str4 = nv9Var.d;
                Double d = nv9Var.g;
                ea8 ea8Var = nv9Var.j;
                String string = ea8Var != null ? ea8Var.toString() : null;
                String strS = gk7.s(nv9Var);
                Integer numB = gk7.B(nv9Var);
                String strA = gk7.A(nv9Var);
                str.getClass();
                str2.getClass();
                fj3Var.o(new nj3(r48.q, str, str2, num != null ? String.valueOf(num.intValue()) : null, str3, str4, d, string, strS, numB, strA, null, null, null, null, null, null, null, 260096));
                return woiVar;
            default:
                nv9 nv9Var2 = (nv9) obj;
                ((ut5) obj2).p(nv9Var2.a, nv9Var2.b);
                return woiVar;
        }
    }
}

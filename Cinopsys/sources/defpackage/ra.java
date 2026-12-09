package defpackage;

import android.content.SharedPreferences;
import android.util.Log;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ra implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ra(int i, Object obj, byte b) {
        this.q = b;
        this.t = i;
        this.u = obj;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        boolean zA1;
        byte b = this.q;
        float f = 0.0f;
        woi woiVar = woi.a;
        Object obj2 = this.u;
        int i = this.t;
        switch (b) {
            case 0:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                gb gbVar = (gb) ((ib) ((d5g) obj2).getValue()).b.get(i);
                xcdVar.o(gbVar.c);
                xcdVar.p(gbVar.c);
                xcdVar.c(gbVar.d);
                return woiVar;
            case 1:
                xqe xqeVar = (xqe) obj2;
                xcd xcdVar2 = (xcd) obj;
                xcdVar2.getClass();
                try {
                    f = xqeVar.e.f();
                    break;
                } catch (IllegalStateException unused) {
                }
                float fE = qf2.e(xqeVar, f, i, Float.intBitsToFloat((int) (xcdVar2.I & 4294967295L)));
                xcdVar2.o(fE);
                xcdVar2.p(fE);
                xcdVar2.v(v7h.I(0.5f, 1.0f));
                return woiVar;
            case 2:
                float[] fArr = (float[]) obj2;
                int iIntValue = ((Integer) obj).intValue();
                int i2 = iIntValue * 3;
                String strK = bvc.k(cg5.t("float3(", fArr[i2], ", ", fArr[i2 + 1], ", "), fArr[i2 + 2], ")");
                return iIntValue < i + (-1) ? tb2.l("    if (i < ", iIntValue, ".5) return ", strK, ";") : lra.p("    return ", strK, ";");
            case 3:
                v70 v70Var = (v70) obj2;
                ((JSONObject) obj).getClass();
                se8 se8Var = se8.VERBOSE;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.v("[Purchases] - " + se8Var.name(), "Synced diagnostics file successfully.");
                }
                ((SharedPreferences) ((zj7) ((pe8) v70Var.q).t).getValue()).edit().remove("consecutive_failures_count").apply();
                ((f64) v70Var.t).n(i);
                ((AtomicBoolean) v70Var.x).set(false);
                return woiVar;
            case 4:
                StringBuilder sb = (StringBuilder) obj2;
                b9e b9eVar = (b9e) obj;
                b9eVar.getClass();
                Iterator it = d9e.P(b9eVar, i).iterator();
                while (it.hasNext()) {
                    sb.append((String) it.next());
                    sb.append("\n");
                }
                return woiVar;
            case 5:
                zA1 = ((lk5) obj).A1(i);
                ((o1d) obj2).q = Boolean.valueOf(zA1);
                break;
            case 6:
                List list = (List) obj2;
                xcd xcdVar3 = (xcd) obj;
                xcdVar3.getClass();
                xcdVar3.m(((Number) ((i < 0 || i >= list.size()) ? Float.valueOf(0.0f) : list.get(i))).floatValue());
                return woiVar;
            case 7:
                ujc ujcVar = (ujc) obj;
                ujcVar.getClass();
                if (((g4d) obj2).k(i)) {
                    ayc.w(ujcVar);
                }
                return woiVar;
            case 8:
                qx3 qx3Var = (qx3) obj2;
                xcd xcdVar4 = (xcd) obj;
                xcdVar4.getClass();
                m2b m2bVar = qx3Var.e;
                if (i < 0 || i > qx3Var.m()) {
                    m17.a("page " + i + " is not within the range 0 to " + qx3Var.m());
                }
                float fAbs = Math.abs((i - ((c4b) m2bVar.u).h()) - ((b4b) m2bVar.v).h());
                if (fAbs > 1.0f) {
                    fAbs = 1.0f;
                }
                float fW = tl8.w(1.0f, 0.88f, fAbs);
                xcdVar4.o(fW);
                xcdVar4.p(fW);
                return woiVar;
            case 9:
                zA1 = ((List) obj).addAll(i, (Collection) obj2);
                break;
            case 10:
                mzf mzfVar = (mzf) obj2;
                b1d b1dVar = (b1d) obj;
                b1dVar.getClass();
                if (!e77.i(mzfVar.get(Integer.valueOf(i)), b1dVar)) {
                    mzfVar.put(Integer.valueOf(i), b1dVar);
                }
                return woiVar;
            default:
                kad kadVar = (kad) obj;
                bvc.u(kadVar, i, "id", false);
                kadVar.h = edg.v0(kadVar.a.c(nfa.Companion.serializer(), (nfa) obj2));
                return woiVar;
        }
        return Boolean.valueOf(zA1);
    }

    public /* synthetic */ ra(Object obj, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
    }
}

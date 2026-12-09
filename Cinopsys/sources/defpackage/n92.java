package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class n92 implements id7 {
    public static final n92 a = new n92();
    public static final ke0 b = j92.a.b;

    public static void f(String str) {
        se8 se8Var = se8.WARN;
        if (m23.a.compareTo(se8Var) <= 0) {
            Log.w(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Skipping malformed checkpoint rule: " + str + '.');
        }
    }

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        m92 m92Var;
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        if (tmbVar == null) {
            throw new o9e("Checkpoint rules can only be deserialized from JSON.");
        }
        Object objM = tmbVar.m();
        boolean zI = e77.i(objM, mb7.INSTANCE);
        mp4 mp4Var = mp4.q;
        if (!zI) {
            if (objM instanceof ja7) {
                ArrayList arrayList = new ArrayList();
                for (wa7 wa7Var : (Iterable) objM) {
                    try {
                        ha7 ha7VarD = tmbVar.d();
                        ha7VarD.getClass();
                        m92Var = (m92) ha7VarD.a(m92.Companion.serializer(), wa7Var);
                        String str = m92Var.b.length() == 0 ? "missing 'audience_id'" : m92Var.c.length() == 0 ? "missing 'workflow_id'" : null;
                        if (str != null) {
                            f(str);
                            m92Var = null;
                        }
                    } catch (o9e unused) {
                        f("invalid structure");
                    }
                    if (m92Var != null) {
                        arrayList.add(m92Var);
                    }
                }
                return arrayList;
            }
            se8 se8Var = se8.WARN;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.w("[Purchases] - " + se8Var.name(), "Skipping malformed checkpoint rules: expected an array.");
            }
        }
        return mp4Var;
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        List list = (List) obj;
        list.getClass();
        j92.a.d(yp4Var, list);
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}

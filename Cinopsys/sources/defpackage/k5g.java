package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class k5g implements id7 {
    public static final k5g a = new k5g();
    public static final i9e b = pb7.Companion.serializer().e();

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        k3b k3bVar;
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        if (tmbVar != null) {
            wa7 wa7VarM = tmbVar.m();
            pb7 pb7Var = wa7VarM instanceof pb7 ? (pb7) wa7VarM : null;
            if (pb7Var != null) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : pb7Var.q.entrySet()) {
                    String str = (String) entry.getKey();
                    try {
                        j5g j5gVar = (j5g) tmbVar.d().a(j5g.Companion.serializer(), (wa7) entry.getValue());
                        if (j5gVar.b instanceof mb7) {
                            j5gVar = null;
                        }
                        k3bVar = j5gVar != null ? new k3b(str, j5gVar) : null;
                    } catch (IllegalArgumentException unused) {
                    }
                    if (k3bVar != null) {
                        arrayList.add(k3bVar);
                    }
                }
                return jk8.b0(arrayList);
            }
        }
        return np4.q;
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((Map) obj).getClass();
        throw new zca("Serialization is not implemented because it is not needed.");
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}

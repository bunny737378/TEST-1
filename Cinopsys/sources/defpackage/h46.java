package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class h46 implements id7 {
    public static final h46 a = new h46();
    public static final crb b = zsk.e("GoogleList", zqb.M);

    @Override // defpackage.id7
    public final Object c(jv3 jv3Var) {
        ja7 ja7Var = null;
        tmb tmbVar = jv3Var instanceof tmb ? (tmb) jv3Var : null;
        if (tmbVar == null) {
            ds.r("This serializer can be used only with JSON format");
            return null;
        }
        wa7 wa7Var = (wa7) xa7.g(tmbVar.m()).get("google");
        if (wa7Var != null) {
            ja7 ja7Var2 = wa7Var instanceof ja7 ? (ja7) wa7Var : null;
            if (ja7Var2 == null) {
                xa7.c(wa7Var, "JsonArray");
                throw null;
            }
            ja7Var = ja7Var2;
        }
        if (ja7Var == null) {
            return mp4.q;
        }
        ArrayList arrayList = new ArrayList(rl2.t0(ja7Var, 10));
        Iterator it = ja7Var.q.iterator();
        while (it.hasNext()) {
            arrayList.add(xa7.h((wa7) it.next()).d());
        }
        return arrayList;
    }

    @Override // defpackage.id7
    public final void d(yp4 yp4Var, Object obj) {
        ((List) obj).getClass();
        throw new UnsupportedOperationException("Serialization is not supported");
    }

    @Override // defpackage.id7
    public final i9e e() {
        return b;
    }
}

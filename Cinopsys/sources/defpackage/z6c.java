package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class z6c {
    public final wv0 a;
    public final mv9 b;
    public final ate c;
    public final wu4 d;
    public final sc6 e;
    public final l0f f;
    public final qba g;

    public z6c(wv0 wv0Var, mv9 mv9Var, ate ateVar, wu4 wu4Var, sc6 sc6Var, l0f l0fVar, qba qbaVar) {
        wv0Var.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        wu4Var.getClass();
        sc6Var.getClass();
        l0fVar.getClass();
        qbaVar.getClass();
        this.a = wv0Var;
        this.b = mv9Var;
        this.c = ateVar;
        this.d = wu4Var;
        this.e = sc6Var;
        this.f = l0fVar;
        this.g = qbaVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(ArrayList arrayList, boolean z, ja3 ja3Var) {
        r6c r6cVar;
        if (ja3Var instanceof r6c) {
            r6cVar = (r6c) ja3Var;
            int i = r6cVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                r6cVar.x = i - Integer.MIN_VALUE;
            } else {
                r6cVar = new r6c(this, ja3Var);
            }
        } else {
            r6cVar = new r6c(this, ja3Var);
        }
        Object objO = r6cVar.v;
        int i2 = r6cVar.x;
        if (i2 == 0) {
            d26.N(objO);
            if (arrayList.isEmpty()) {
                return np4.q;
            }
            gu3 gu3Var = gu3.a;
            s6c s6cVar = new s6c(this, gu3.B(), z, null);
            r6cVar.x = 1;
            objO = ul8.o(arrayList, 900, s6cVar, r6cVar);
            jc3 jc3Var = jc3.q;
            if (objO == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objO);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : (Iterable) objO) {
            if (((fze) obj).a() != null) {
                arrayList2.add(obj);
            }
        }
        int iQ = kk8.Q(rl2.t0(arrayList2, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            fze fzeVar = (fze) obj2;
            String strB = fzeVar.b();
            String strA = fzeVar.a();
            strA.getClass();
            linkedHashMap.put(strB, strA);
        }
        return linkedHashMap;
    }

    public final rg5 b(boolean z, kv1 kv1Var) {
        kv1Var.getClass();
        byte b = 1;
        return leg.a0(di5.b(new c83(this.f.b, v8h.a(), new ue9(b), b), new t6c(null, z, this, kv1Var, (byte) 0)));
    }

    public final rg5 c(boolean z, kv1 kv1Var) {
        kv1Var.getClass();
        return leg.a0(di5.b(new c83(this.f.b, v8h.a(), new ue9((byte) 2), (byte) 1), new t6c(null, z, this, kv1Var, (byte) 1)));
    }

    public final c83 d(boolean z) {
        ja3 ja3Var = null;
        return jn4.D(this.c.a, new String[]{"hidden_items", "shows", "show_genre_concat", "media_cache"}, new ab4(z ? 1 : 0, ja3Var, (byte) 22, false));
    }

    public final rg5 e(boolean z) {
        byte b = 1;
        return leg.a0(di5.b(new c83(this.f.b, v8h.a(), new ue9((byte) 3), b), new v6c(null, this, z, b)));
    }

    public final rg5 f(boolean z) {
        l0f l0fVar = this.f;
        return leg.a0(di5.b(bv3.p(l0fVar.b, l0fVar.d, v8h.a(), new x6c(4, null)), new w6c(null, this, z)));
    }

    public final rg5 g(boolean z) {
        return leg.a0(di5.b(new c83(this.f.b, v8h.a(), new ue9((byte) 4), (byte) 1), new v6c(null, this, z, (byte) 2)));
    }
}

package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class t0g extends pzi {
    public final wv0 b;
    public final Map c;
    public final ixb d;
    public final w0g e;
    public final i0g f;
    public final String g;
    public final LinkedHashMap h;
    public final LinkedHashSet i;
    public final n5g j;
    public final oyc k;

    /* JADX WARN: Code duplicated, block: B:8:0x00b9  */
    public t0g(wv0 wv0Var, c0g c0gVar, Map map, ixb ixbVar, w0g w0gVar) {
        Object value;
        j0g j0gVar;
        i0g i0gVar;
        String str;
        byte b;
        boolean z;
        this.b = wv0Var;
        this.c = map;
        this.d = ixbVar;
        this.e = w0gVar;
        i0g i0gVar2 = i0g.t;
        byte b2 = 1;
        k3b k3bVar = new k3b(i0gVar2, 1);
        i0g i0gVar3 = i0g.u;
        k3b k3bVar2 = new k3b(i0gVar3, 1);
        i0g i0gVar4 = i0g.v;
        k3b[] k3bVarArr = {k3bVar, k3bVar2, new k3b(i0gVar4, 1)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(kk8.Q(3));
        jk8.Y(linkedHashMap, k3bVarArr);
        this.h = linkedHashMap;
        this.i = new LinkedHashSet();
        tdb tdbVarX = ayc.X(new k3b(i0gVar2, new z0g()), new k3b(i0gVar3, new z0g()), new k3b(i0gVar4, new z0g()));
        deb debVar = deb.v;
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        n5g n5gVarA = o5g.a(new j0g(i0gVar2, tdbVarX, debVar, vdbVar, null, "", false, null, false));
        this.j = n5gVarA;
        this.k = rn3.s(n5gVarA);
        this.f = c0gVar.b;
        this.g = c0gVar.a;
        do {
            value = n5gVarA.getValue();
            j0gVar = (j0g) value;
            i0gVar = this.f;
            str = this.g;
            b = 0;
            if (e77.i(str, "me")) {
                Set set = gw0.b;
                wv0 wv0Var2 = this.b;
                wv0Var2.getClass();
                if (wv0Var2 == wv0.x) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        } while (!n5gVarA.i(value, j0g.a(j0gVar, i0gVar, null, null, null, null, str, false, null, z, 222)));
        y0g y0gVarE = e();
        ja3 ja3Var = null;
        if (y0gVarE != null) {
            i53.A(e9e.r(this), null, null, new p0g(y0gVarE, this, ja3Var, b), 3);
            i53.A(e9e.r(this), null, null, new p0g(y0gVarE, this, ja3Var, b2), 3);
        }
        i53.A(e9e.r(this), null, null, new l0g(this, ja3Var, b2), 3);
        if (e77.i(this.g, "me")) {
            Iterator it = i0g.x.iterator();
            while (it.hasNext()) {
                i53.A(e9e.r(this), null, null, new rzd((byte) 19, ja3Var, it.next(), (Object) this), 3);
            }
            i53.A(e9e.r(this), null, null, new l0g(this, ja3Var, b), 3);
            return;
        }
        this.i.add(this.f);
        if (this.g.length() == 0) {
            return;
        }
        h(this.f, new n6f((byte) 25));
        i53.A(e9e.r(this), null, null, new l0g(this, ja3Var, (byte) 2), 3);
    }

    public final y0g e() {
        return (y0g) this.c.get(this.b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008d, code lost:
    
        if (r3 != r13) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a0, code lost:
    
        if (r3 != r13) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00af, code lost:
    
        if (r3 == r13) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.i0g r23, int r24, defpackage.la3 r25) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t0g.f(i0g, int, la3):java.lang.Object");
    }

    public final void g(zzf zzfVar) {
        Object value;
        Object value2;
        byte b = 1;
        boolean zEquals = zzfVar.equals(uzf.a);
        byte b2 = 0;
        n5g n5gVar = this.j;
        ja3 ja3Var = null;
        if (zEquals) {
            i0g i0gVar = ((j0g) n5gVar.getValue()).a;
            z0g z0gVar = (z0g) ((j0g) n5gVar.getValue()).b.get(i0gVar);
            if (z0gVar == null || z0gVar.b || !z0gVar.d) {
                return;
            }
            h(i0gVar, new n6f((byte) 29));
            i53.A(e9e.r(this), null, null, new s0g(this, i0gVar, ja3Var, b2), 3);
            return;
        }
        boolean zEquals2 = zzfVar.equals(wzf.a);
        byte b3 = 2;
        LinkedHashMap linkedHashMap = this.h;
        LinkedHashSet linkedHashSet = this.i;
        String str = this.g;
        if (zEquals2) {
            i0g i0gVar2 = ((j0g) n5gVar.getValue()).a;
            if (e77.i(str, "me")) {
                h(i0gVar2, new k0g(b));
                return;
            }
            linkedHashSet.add(i0gVar2);
            linkedHashMap.put(i0gVar2, 1);
            h(i0gVar2, new k0g(b3));
            i53.A(e9e.r(this), null, null, new s0g(this, i0gVar2, ja3Var, b), 3);
            return;
        }
        if (zzfVar instanceof tzf) {
            String str2 = ((tzf) zzfVar).a;
            y0g y0gVarE = e();
            if (y0gVarE != null) {
                i53.A(e9e.r(this), null, null, new q0g(y0gVarE, str2, this, ja3Var, (byte) 0), 3);
                return;
            }
            return;
        }
        if (zzfVar instanceof yzf) {
            String str3 = ((yzf) zzfVar).a;
            y0g y0gVarE2 = e();
            if (y0gVarE2 != null) {
                i53.A(e9e.r(this), null, null, new q0g(y0gVarE2, str3, this, ja3Var, (byte) 2), 3);
                return;
            }
            return;
        }
        if (zzfVar instanceof vzf) {
            String str4 = ((vzf) zzfVar).a;
            y0g y0gVarE3 = e();
            if (y0gVarE3 != null) {
                i53.A(e9e.r(this), null, null, new q0g(y0gVarE3, str4, this, ja3Var, (byte) 1), 3);
                return;
            }
            return;
        }
        if (zzfVar.equals(szf.a)) {
            do {
                value2 = n5gVar.getValue();
            } while (!n5gVar.i(value2, j0g.a((j0g) value2, null, null, null, null, null, null, false, null, false, 495)));
            return;
        }
        if (!(zzfVar instanceof xzf)) {
            qp3.c();
            return;
        }
        i0g i0gVar3 = ((xzf) zzfVar).a;
        if (i0gVar3 != ((j0g) n5gVar.getValue()).a) {
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, j0g.a((j0g) value, i0gVar3, null, null, null, null, null, false, null, false, 510)));
            if (e77.i(str, "me") || linkedHashSet.contains(i0gVar3)) {
                return;
            }
            linkedHashSet.add(i0gVar3);
            linkedHashMap.put(i0gVar3, 1);
            h(i0gVar3, new k0g(b2));
            i53.A(e9e.r(this), null, null, new s0g(this, i0gVar3, ja3Var, b3), 3);
        }
    }

    public final void h(i0g i0gVar, gt5 gt5Var) {
        n5g n5gVar;
        Object value;
        j0g j0gVar;
        z0g z0gVar;
        do {
            n5gVar = this.j;
            value = n5gVar.getValue();
            j0gVar = (j0g) value;
            z0gVar = (z0g) j0gVar.b.get(i0gVar);
            if (z0gVar == null) {
                z0gVar = new z0g();
            }
        } while (!n5gVar.i(value, j0g.a(j0gVar, null, ayc.l0(j0gVar.b).i(i0gVar, gt5Var.j(z0gVar)), null, null, null, null, false, null, false, 509)));
    }
}

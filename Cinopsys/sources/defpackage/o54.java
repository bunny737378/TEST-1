package defpackage;

import j$.time.LocalDate;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class o54 extends pzi {
    public final f44 b;
    public final w44 c;
    public final p8g d;
    public final cd9 e;
    public final hg7 f;
    public final l0f g;
    public final bjg h;
    public final h4d i;
    public final hdd j;
    public final ce5 k;
    public final fc0 l;
    public final ac3 m;
    public final ock n;
    public final n5g o;
    public final oyc p;
    public final ef8 q;
    public final LinkedHashMap r;
    public p4g s;
    public p4g t;
    public final vmb u;
    public final LinkedHashMap v;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [ja3, lc3, yb3] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    public o54(f44 f44Var, w44 w44Var, p8g p8gVar, cd9 cd9Var, hg7 hg7Var, l0f l0fVar, bjg bjgVar, h4d h4dVar, hdd hddVar, ce5 ce5Var, fc0 fc0Var, ac3 ac3Var, ock ockVar) {
        byte b;
        byte b2;
        ?? r13;
        int year;
        int iX;
        int year2;
        y9h w9hVar;
        this.b = f44Var;
        this.c = w44Var;
        this.d = p8gVar;
        this.e = cd9Var;
        this.f = hg7Var;
        this.g = l0fVar;
        this.h = bjgVar;
        this.i = h4dVar;
        this.j = hddVar;
        this.k = ce5Var;
        this.l = fc0Var;
        this.m = ac3Var;
        this.n = ockVar;
        p7g p7gVar = new p7g(true);
        gu3 gu3Var = gu3.a;
        ea8 ea8VarN = gu3.N();
        ws4 ws4Var = z9h.w;
        int iQ = kk8.Q(rl2.t0(ws4Var, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ < 16 ? 16 : iQ);
        Iterator it = ws4Var.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            y9h w9hVar2 = v9h.a;
            if (!zHasNext) {
                tdb tdbVarL0 = ayc.l0(linkedHashMap);
                z9h z9hVar = z9h.q;
                dvf dvfVar = dvf.t;
                n5g n5gVarA = o5g.a(new x44(false, p7gVar, z9hVar, tdbVarL0, dvfVar, dvfVar, xs9.q, zd9.q, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 3, false, null));
                this.o = n5gVarA;
                this.p = rn3.s(n5gVarA);
                this.q = new ef8("DetailedStatsVM");
                this.r = new LinkedHashMap();
                this.u = new vmb((byte) 7);
                this.v = new LinkedHashMap();
                f44 f44Var2 = this.b;
                z9h z9hVar2 = f44Var2.a;
                Integer num = f44Var2.b;
                Integer num2 = f44Var2.c;
                if (z9hVar2 != null) {
                    int iOrdinal = z9hVar2.ordinal();
                    b = 1;
                    b2 = 2;
                    if (iOrdinal == 0) {
                        r13 = 0;
                    } else if (iOrdinal == 1) {
                        r13 = 0;
                        if (num != null) {
                            year = num.intValue();
                        } else {
                            gu3 gu3Var2 = gu3.a;
                            year = gu3.N().q.getYear();
                        }
                        if (num2 != null) {
                            iX = num2.intValue();
                        } else {
                            gu3 gu3Var3 = gu3.a;
                            iX = gk7.x(gu3.N().c());
                        }
                        w9hVar2 = new w9h(year, iX);
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            throw null;
                        }
                        if (num != null) {
                            year2 = num.intValue();
                        } else {
                            gu3 gu3Var4 = gu3.a;
                            year2 = gu3.N().q.getYear();
                        }
                        w9hVar2 = new x9h(year2);
                        r13 = 0;
                    }
                    while (true) {
                        Object value = n5gVarA.getValue();
                        z9h z9hVar3 = z9hVar2;
                        x44 x44VarA = x44.a((x44) value, false, null, z9hVar3, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108859);
                        tdb tdbVar = x44VarA.d;
                        ccb ccbVar = (ccb) jk8.R(z9hVar3, tdbVar);
                        ccbVar.getClass();
                        if (n5gVarA.i(value, x44.a(x44VarA, false, null, null, tdbVar.i(z9hVar3, ccb.a(ccbVar, w9hVar2, null, false, null, 14)), null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108855))) {
                            break;
                        } else {
                            z9hVar2 = z9hVar3;
                        }
                    }
                } else {
                    b = 1;
                    b2 = 2;
                    r13 = 0;
                }
                a9g a9gVarE = this.i.e();
                this.l.getClass();
                if (!b9g.b(a9gVarE)) {
                    n5g n5gVar = this.o;
                    while (true) {
                        Object value2 = n5gVar.getValue();
                        a9g a9gVar = a9gVarE;
                        if (n5gVar.i(value2, x44.a((x44) value2, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, a9gVarE, 29360127))) {
                            break;
                        } else {
                            a9gVarE = a9gVar;
                        }
                    }
                } else {
                    i53.A(e9e.r(this), r13, r13, new n93((byte) 9, r13, this, a9gVarE), 3);
                }
                i53.A(e9e.r(this), r13, r13, new b54(this, r13, b2), 3);
                i53.A(e9e.r(this), r13, r13, new b54(this, r13, b), 3);
                i53.A(e9e.r(this), r13, r13, new b54(this, r13, (byte) 0), 3);
                return;
            }
            Object next = it.next();
            z9h z9hVar4 = (z9h) next;
            z9hVar4.getClass();
            LocalDate localDate = ea8VarN.q;
            int iOrdinal2 = z9hVar4.ordinal();
            if (iOrdinal2 == 0) {
                w9hVar = w9hVar2;
            } else if (iOrdinal2 == 1) {
                w9hVar = new w9h(localDate.getYear(), gk7.x(ea8VarN.c()));
            } else {
                if (iOrdinal2 != 2) {
                    qp3.c();
                    throw null;
                }
                w9hVar = new x9h(localDate.getYear());
            }
            linkedHashMap.put(next, new ccb(w9hVar, null, false, null));
        }
    }

    public final u97 e(z9h z9hVar, boolean z) {
        Object value;
        x44 x44Var;
        tdb tdbVar;
        ccb ccbVar;
        p4g p4gVar;
        o54 o54Var = this;
        n5g n5gVar = o54Var.o;
        if (z9hVar == ((x44) n5gVar.getValue()).c && (p4gVar = o54Var.t) != null) {
            p4gVar.l(null);
        }
        y9h y9hVar = ((ccb) jk8.R(z9hVar, ((x44) n5gVar.getValue()).d)).a;
        zbb zbbVar = new zbb(y9hVar, ((Boolean) o54Var.g.c.q.getValue()).booleanValue() ? 1 : 0, ((x44) n5gVar.getValue()).g);
        LinkedHashMap linkedHashMap = o54Var.r;
        if (z && z9hVar == ((x44) n5gVar.getValue()).c) {
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) o54Var.u.t;
            ecb ecbVar = (ecb) linkedHashMap2.remove(zbbVar);
            if (ecbVar != null) {
                linkedHashMap2.put(zbbVar, ecbVar);
            } else {
                ecbVar = null;
            }
            if (ecbVar == null) {
                p4g p4gVar2 = o54Var.s;
                if (p4gVar2 != null) {
                    p4gVar2.l(null);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    z9h z9hVar2 = (z9h) entry.getKey();
                    z44 z44Var = (z44) entry.getValue();
                    if (z9hVar2 != z9hVar && z44Var.b.c()) {
                        linkedHashMap3.put(entry.getKey(), entry.getValue());
                    }
                }
                for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                    z9h z9hVar3 = (z9h) entry2.getKey();
                    ((z44) entry2.getValue()).b.l(null);
                    do {
                        value = n5gVar.getValue();
                        x44Var = (x44) value;
                        x44Var.getClass();
                        z9hVar3.getClass();
                        tdbVar = x44Var.d;
                        ccbVar = (ccb) jk8.R(z9hVar3, tdbVar);
                        ccbVar.getClass();
                    } while (!n5gVar.i(value, x44.a(x44Var, false, null, null, tdbVar.i(z9hVar3, ccb.a(ccbVar, null, null, false, null, 11)), null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108855)));
                }
            }
        }
        z44 z44Var2 = (z44) linkedHashMap.get(z9hVar);
        if (z44Var2 != null) {
            p4g p4gVar3 = z44Var2.b;
            if (z44Var2.a.equals(zbbVar) && p4gVar3.c()) {
                return p4gVar3;
            }
            p4gVar3.l(null);
        }
        while (true) {
            Object value2 = n5gVar.getValue();
            x44 x44Var2 = (x44) value2;
            x44Var2.getClass();
            z9hVar.getClass();
            x44 x44VarS0 = hz1.S0(x44Var2, z9hVar, new q21((byte) 2, z));
            if (z && z9hVar == x44Var2.c) {
                x44VarS0 = x44.a(x44VarS0, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 62915583);
            }
            w44 w44Var = o54Var.c;
            wv0 wv0Var = w44Var.a;
            gw0 gw0Var = w44Var.i;
            Set set = gw0.b;
            if (n5gVar.i(value2, x44.a(x44VarS0, false, new p7g(gw0Var.b(wv0Var, ty1.h0, null)), null, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108861))) {
                p4g p4gVarA = i53.A(e9e.r(o54Var), null, null, new kd((Object) o54Var, (Object) zbbVar, (Object) z9hVar, (Object) y9hVar, (ja3) null, (byte) 12), 3);
                linkedHashMap.put(z9hVar, new z44(zbbVar, p4gVarA));
                return p4gVarA;
            }
            o54Var = this;
        }
    }

    public final void f() {
        p4g p4gVar = this.s;
        ja3 ja3Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.s = i53.A(e9e.r(this), null, null, new kd((byte) 13, ja3Var, (Object) ((x44) this.o.getValue()).c, (Object) this), 3);
    }

    public final void g() {
        w44 w44Var = this.c;
        w44Var.l = null;
        w44Var.n = null;
        this.d.g = null;
        ((LinkedHashMap) this.u.t).clear();
        this.v.clear();
        p4g p4gVar = this.s;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        Iterator it = this.r.values().iterator();
        while (it.hasNext()) {
            ((z44) it.next()).b.l(null);
        }
        this.r.clear();
        e(((x44) this.o.getValue()).c, false);
    }

    public final void h(y9h y9hVar) {
        z9h z9hVar;
        y9h y9hVar2 = y9hVar;
        if (y9hVar2.equals(v9h.a)) {
            z9hVar = z9h.q;
        } else if (y9hVar2 instanceof w9h) {
            z9hVar = z9h.t;
        } else {
            if (!(y9hVar2 instanceof x9h)) {
                qp3.c();
                return;
            }
            z9hVar = z9h.u;
        }
        z9h z9hVar2 = z9hVar;
        while (true) {
            n5g n5gVar = this.o;
            Object value = n5gVar.getValue();
            x44 x44VarA = x44.a((x44) value, false, null, z9hVar2, null, null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108859);
            z9h z9hVar3 = z9hVar2;
            tdb tdbVar = x44VarA.d;
            ccb ccbVar = (ccb) jk8.R(z9hVar3, tdbVar);
            ccbVar.getClass();
            if (n5gVar.i(value, x44.a(x44VarA, false, null, null, tdbVar.i(z9hVar3, ccb.a(ccbVar, y9hVar2, null, false, null, 14)), null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108855))) {
                e(z9hVar3, true);
                return;
            } else {
                y9hVar2 = y9hVar;
                z9hVar2 = z9hVar3;
            }
        }
    }
}

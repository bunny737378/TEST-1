package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class n8g extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public Serializable B;
    public Object C;
    public Object D;
    public Object E;
    public Object F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ byte w = 1;
    public int x;
    public boolean y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8g(k8g k8gVar, p8g p8gVar, int i, String str, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.E = k8gVar;
        this.F = p8gVar;
        this.x = i;
        this.G = str;
        this.A = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((n8g) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.G;
        switch (b) {
            case 0:
                return new n8g((k8g) this.E, (p8g) this.F, this.x, (String) obj2, this.A, ja3Var);
            default:
                return new n8g((f7i) obj2, this.A, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:101:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:104:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:105:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:109:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:112:0x030e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0313  */
    /* JADX WARN: Code duplicated, block: B:116:0x0325  */
    /* JADX WARN: Code duplicated, block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0165 A[Catch: Exception -> 0x01b6, CancellationException -> 0x01d1, TryCatch #0 {CancellationException -> 0x01d1, blocks: (B:12:0x003f, B:49:0x0179, B:51:0x017f, B:56:0x01a3, B:58:0x01a8, B:16:0x005b, B:46:0x0156, B:48:0x0165, B:19:0x0074, B:44:0x0133, B:22:0x0089, B:37:0x0108, B:40:0x0112, B:41:0x0116, B:57:0x01a6, B:25:0x009e, B:32:0x00c9, B:34:0x0101, B:29:0x00a9), top: B:119:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:55:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:87:0x0263  */
    /* JADX WARN: Code duplicated, block: B:93:0x029a  */
    /* JADX WARN: Code duplicated, block: B:97:0x02aa A[LOOP:1: B:95:0x02a4->B:97:0x02aa, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Serializable, java.lang.Object, pr7[]] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Serializable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r1v57 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14 */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objM0;
        rr7 rr7Var;
        Object objK;
        ?? r5;
        ?? r1;
        Object objV;
        ?? r2;
        ?? r3;
        int iQ;
        LinkedHashMap linkedHashMap;
        Integer num;
        int iIntValue;
        Integer num2;
        int iIntValue2;
        Integer num3;
        int iIntValue3;
        Integer num4;
        int iIntValue4;
        f7i f7iVar;
        int iF;
        m1d m1dVar;
        LinkedHashSet linkedHashSet;
        Object objH;
        b6i b6iVar;
        r5i r5iVar;
        m1d m1dVar2;
        d6i d6iVar;
        LinkedHashSet linkedHashSet2;
        int i;
        Object objF;
        m1d m1dVar3;
        boolean zBooleanValue;
        Object objM1;
        m1d m1dVar4;
        LinkedHashSet linkedHashSet3;
        Set setL0;
        Object objQ;
        Set setL1;
        Iterator it;
        boolean z;
        f7i f7iVar2;
        m1d m1dVar5;
        byte b = this.w;
        ?? r7 = 0;
        boolean z2 = this.A;
        jc3 jc3Var = jc3.q;
        Object obj2 = this.G;
        ?? r10 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                p8g p8gVar = (p8g) this.F;
                mv9 mv9Var = p8gVar.a;
                byte b2 = this.z;
                rr7 rr7Var2 = rr7.x;
                if (b2 == 0) {
                    d26.N(obj);
                    if (((k8g) this.E) != k8g.q) {
                        ate ateVar = p8gVar.c;
                        this.z = (byte) 3;
                        objM0 = leg.M0(this, new f7((String) obj2, z2, null), ateVar.a, true, false);
                        if (objM0 == jc3Var) {
                            return jc3Var;
                        }
                        Iterable<sr7> iterable = (Iterable) objM0;
                        iQ = kk8.Q(rl2.t0(iterable, 10));
                        if (iQ < 16) {
                            iQ = 16;
                        }
                        linkedHashMap = new LinkedHashMap(iQ);
                        for (sr7 sr7Var : iterable) {
                            linkedHashMap.put(sr7Var.a, new Integer(sr7Var.b));
                        }
                        num = (Integer) linkedHashMap.get("watching");
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        pr7 pr7Var = new pr7(rr7.t, iIntValue);
                        num2 = (Integer) linkedHashMap.get("caught_up");
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        pr7 pr7Var2 = new pr7(rr7.u, iIntValue2);
                        num3 = (Integer) linkedHashMap.get("finished");
                        if (num3 != null) {
                            iIntValue3 = num3.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        pr7 pr7Var3 = new pr7(rr7.v, iIntValue3);
                        num4 = (Integer) linkedHashMap.get("on_hold");
                        if (num4 != null) {
                            iIntValue4 = num4.intValue();
                        } else {
                            iIntValue4 = 0;
                        }
                        pr7 pr7Var4 = new pr7(rr7.w, iIntValue4);
                        Integer num5 = (Integer) linkedHashMap.get("watchlist");
                        return bn1.O(pr7Var, pr7Var2, pr7Var3, pr7Var4, new pr7(rr7Var2, num5 != null ? num5.intValue() : 0));
                    }
                    ?? r4 = new pr7[2];
                    int i2 = this.x;
                    this.B = r4;
                    this.C = r4;
                    rr7Var = rr7.q;
                    this.D = rr7Var;
                    this.y = false;
                    this.z = (byte) 1;
                    objK = mv9Var.k(i2, this);
                    if (objK == jc3Var) {
                        return jc3Var;
                    }
                    r5 = r4;
                    r1 = r4;
                    r5[r7] = new pr7(rr7Var, ((List) objK).size());
                    c83 c83VarO = mv9Var.o();
                    this.B = r1;
                    this.C = r1;
                    this.D = rr7Var2;
                    this.y = true;
                    this.z = (byte) 2;
                    objV = bf3.v(c83VarO, this);
                    if (objV != jc3Var) {
                        return jc3Var;
                    }
                    r2 = r1;
                    r3 = r1;
                } else if (b2 == 1) {
                    boolean z3 = this.y;
                    rr7 rr7Var3 = (rr7) this.D;
                    pr7[] pr7VarArr = (pr7[]) this.C;
                    pr7[] pr7VarArr2 = (pr7[]) this.B;
                    d26.N(obj);
                    r5 = pr7VarArr;
                    r1 = pr7VarArr2;
                    rr7Var = rr7Var3;
                    objK = obj;
                    r7 = z3;
                    r5[r7] = new pr7(rr7Var, ((List) objK).size());
                    c83 c83VarO2 = mv9Var.o();
                    this.B = r1;
                    this.C = r1;
                    this.D = rr7Var2;
                    this.y = true;
                    this.z = (byte) 2;
                    objV = bf3.v(c83VarO2, this);
                    if (objV != jc3Var) {
                        return jc3Var;
                    }
                    r2 = r1;
                    r3 = r1;
                } else {
                    if (b2 != 2) {
                        if (b2 != 3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objM0 = obj;
                        Iterable<sr7> iterable2 = (Iterable) objM0;
                        iQ = kk8.Q(rl2.t0(iterable2, 10));
                        if (iQ < 16) {
                            iQ = 16;
                        }
                        linkedHashMap = new LinkedHashMap(iQ);
                        while (r0.hasNext()) {
                            linkedHashMap.put(sr7Var.a, new Integer(sr7Var.b));
                        }
                        num = (Integer) linkedHashMap.get("watching");
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        pr7 pr7Var5 = new pr7(rr7.t, iIntValue);
                        num2 = (Integer) linkedHashMap.get("caught_up");
                        if (num2 != null) {
                            iIntValue2 = num2.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        pr7 pr7Var6 = new pr7(rr7.u, iIntValue2);
                        num3 = (Integer) linkedHashMap.get("finished");
                        if (num3 != null) {
                            iIntValue3 = num3.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        pr7 pr7Var7 = new pr7(rr7.v, iIntValue3);
                        num4 = (Integer) linkedHashMap.get("on_hold");
                        if (num4 != null) {
                            iIntValue4 = num4.intValue();
                        } else {
                            iIntValue4 = 0;
                        }
                        pr7 pr7Var8 = new pr7(rr7.w, iIntValue4);
                        Integer num6 = (Integer) linkedHashMap.get("watchlist");
                        return bn1.O(pr7Var5, pr7Var6, pr7Var7, pr7Var8, new pr7(rr7Var2, num6 != null ? num6.intValue() : 0));
                    }
                    boolean z4 = this.y;
                    rr7Var2 = (rr7) this.D;
                    pr7[] pr7VarArr3 = (pr7[]) this.C;
                    pr7[] pr7VarArr4 = (pr7[]) this.B;
                    d26.N(obj);
                    r2 = pr7VarArr4;
                    r3 = pr7VarArr3;
                    objV = obj;
                    r10 = z4;
                }
                r3[r10] = new pr7(rr7Var2, ((Number) objV).intValue());
                return bn1.O(r2);
            default:
                f7i f7iVar3 = (f7i) obj2;
                q0b q0bVar = f7iVar3.r;
                byte b3 = this.z;
                byte b4 = 5;
                try {
                    try {
                        try {
                            if (b3 != 0) {
                                if (b3 == 1) {
                                    iF = this.x;
                                    linkedHashSet = (LinkedHashSet) this.C;
                                    m1dVar = (m1d) this.B;
                                    d26.N(obj);
                                    objH = obj;
                                } else {
                                    if (b3 == 2) {
                                        int i3 = this.x;
                                        LinkedHashSet linkedHashSet4 = (LinkedHashSet) this.C;
                                        m1dVar3 = (m1d) this.B;
                                        d26.N(obj);
                                        i = i3;
                                        f7iVar = f7iVar3;
                                        linkedHashSet2 = linkedHashSet4;
                                        objF = obj;
                                        zBooleanValue = ((Boolean) objF).booleanValue();
                                        if (zBooleanValue && z2) {
                                            rud rudVar = f7iVar.e;
                                            this.B = m1dVar3;
                                            this.C = linkedHashSet2;
                                            this.x = i;
                                            this.y = zBooleanValue;
                                            this.z = (byte) 3;
                                            objM1 = leg.M0(this, new fv9(ja3Var, (byte) 19), rudVar.a, true, false);
                                            if (objM1 == jc3Var) {
                                                return jc3Var;
                                            }
                                            m1dVar4 = m1dVar3;
                                            linkedHashSet3 = linkedHashSet2;
                                            setL0 = cce.l0(ql2.D1((List) objM1), linkedHashSet3);
                                            this.B = m1dVar4;
                                            this.C = null;
                                            this.D = setL0;
                                            this.x = i;
                                            this.y = zBooleanValue;
                                            this.z = (byte) 4;
                                            objQ = q0bVar.q(172800000L, this);
                                            if (objQ == jc3Var) {
                                                return jc3Var;
                                            }
                                            setL1 = cce.l0(setL0, (Iterable) objQ);
                                            if (setL1.isEmpty()) {
                                                m1dVar3 = m1dVar4;
                                            } else {
                                                setL1.size();
                                                boolean z5 = zBooleanValue;
                                                it = ql2.D0(setL1, 900).iterator();
                                                z = z5;
                                                f7iVar2 = f7iVar;
                                                m1dVar5 = m1dVar4;
                                            }
                                            int i4 = m1dVar3.q;
                                        } else {
                                            int i5 = m1dVar3.q;
                                        }
                                        return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                                    }
                                    if (b3 == 3) {
                                        boolean z6 = this.y;
                                        int i6 = this.x;
                                        linkedHashSet3 = (LinkedHashSet) this.C;
                                        m1dVar4 = (m1d) this.B;
                                        d26.N(obj);
                                        zBooleanValue = z6;
                                        f7iVar = f7iVar3;
                                        i = i6;
                                        objM1 = obj;
                                        setL0 = cce.l0(ql2.D1((List) objM1), linkedHashSet3);
                                        this.B = m1dVar4;
                                        this.C = null;
                                        this.D = setL0;
                                        this.x = i;
                                        this.y = zBooleanValue;
                                        this.z = (byte) 4;
                                        objQ = q0bVar.q(172800000L, this);
                                        if (objQ == jc3Var) {
                                            return jc3Var;
                                        }
                                        setL1 = cce.l0(setL0, (Iterable) objQ);
                                        if (setL1.isEmpty()) {
                                            setL1.size();
                                            boolean z7 = zBooleanValue;
                                            it = ql2.D0(setL1, 900).iterator();
                                            z = z7;
                                            f7iVar2 = f7iVar;
                                            m1dVar5 = m1dVar4;
                                        } else {
                                            m1dVar3 = m1dVar4;
                                        }
                                        int i7 = m1dVar3.q;
                                        return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                                    }
                                    if (b3 == 4) {
                                        boolean z8 = this.y;
                                        int i8 = this.x;
                                        Set set = (Set) this.D;
                                        m1d m1dVar6 = (m1d) this.B;
                                        d26.N(obj);
                                        i = i8;
                                        f7iVar = f7iVar3;
                                        m1dVar4 = m1dVar6;
                                        setL0 = set;
                                        zBooleanValue = z8;
                                        objQ = obj;
                                        setL1 = cce.l0(setL0, (Iterable) objQ);
                                        if (setL1.isEmpty()) {
                                            setL1.size();
                                            boolean z9 = zBooleanValue;
                                            it = ql2.D0(setL1, 900).iterator();
                                            z = z9;
                                            f7iVar2 = f7iVar;
                                            m1dVar5 = m1dVar4;
                                        } else {
                                            m1dVar3 = m1dVar4;
                                        }
                                        int i9 = m1dVar3.q;
                                        return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                                    }
                                    if (b3 != 5) {
                                        ds.r("call to 'resume' before 'invoke' with coroutine");
                                        return null;
                                    }
                                    z = this.y;
                                    int i10 = this.x;
                                    it = (Iterator) this.F;
                                    f7iVar2 = (f7i) this.E;
                                    m1dVar5 = (m1d) this.B;
                                    d26.N(obj);
                                    i = i10;
                                    f7iVar = f7iVar3;
                                }
                                while (it.hasNext()) {
                                    List list = (List) it.next();
                                    rud rudVar2 = f7iVar2.e;
                                    this.B = m1dVar5;
                                    this.C = null;
                                    this.D = null;
                                    this.E = f7iVar2;
                                    this.F = it;
                                    this.x = i;
                                    this.y = z;
                                    this.z = (byte) 5;
                                    if (rudVar2.c(list, this) == jc3Var) {
                                        return jc3Var;
                                    }
                                }
                                zBooleanValue = z;
                                m1dVar3 = m1dVar5;
                                int i11 = m1dVar3.q;
                                return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                            }
                            d26.N(obj);
                            iF = f7iVar3.p.f();
                            m1dVar = new m1d();
                            linkedHashSet = new LinkedHashSet();
                            this.B = m1dVar;
                            this.C = linkedHashSet;
                            this.x = iF;
                            this.z = (byte) 1;
                            objH = q0bVar.h(this);
                            if (objH == jc3Var) {
                                return jc3Var;
                            }
                            objF = f7iVar.f("season ratings", b6iVar, r5iVar, d6iVar, this);
                            if (objF == jc3Var) {
                                return jc3Var;
                            }
                            m1dVar3 = m1dVar2;
                            zBooleanValue = ((Boolean) objF).booleanValue();
                            if (zBooleanValue) {
                                int i12 = m1dVar3.q;
                            } else {
                                int i13 = m1dVar3.q;
                            }
                            return new m60(new z0j(m1dVar3.q, !zBooleanValue));
                        } catch (Exception e) {
                            e = e;
                            leg.g0(f7iVar.u.a, "Failed to pull season ratings", e);
                            String message = e.getMessage();
                            if (message == null) {
                                message = "Unknown error";
                            }
                            return new l60(message, e);
                        }
                        LinkedHashSet linkedHashSet5 = linkedHashSet;
                        Set set2 = (Set) objH;
                        b6iVar = new b6i((byte) 8, iF, ja3Var, f7iVar3);
                        r5iVar = new r5i(f7iVar3, m1dVar, b4);
                        m1dVar2 = m1dVar;
                        d6iVar = new d6i(f7iVar3, m1dVar2, linkedHashSet5, set2, null, (byte) 1);
                        linkedHashSet2 = linkedHashSet5;
                        this.B = m1dVar2;
                        this.C = linkedHashSet2;
                        this.x = iF;
                        this.z = (byte) 2;
                        i = iF;
                        f7iVar = f7iVar3;
                    } catch (CancellationException e2) {
                        throw e2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    f7iVar = f7iVar3;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8g(f7i f7iVar, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.G = f7iVar;
        this.A = z;
    }
}

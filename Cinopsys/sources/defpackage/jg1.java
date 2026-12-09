package defpackage;

import java.io.Serializable;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class jg1 extends ojg implements vt5 {
    public /* synthetic */ ip6 A;
    public final /* synthetic */ boolean B;
    public final /* synthetic */ ut5 C;
    public ln6 w;
    public Serializable x;
    public byte y;
    public /* synthetic */ t8e z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jg1(boolean z, ut5 ut5Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.B = z;
        this.C = ut5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        jg1 jg1Var = new jg1(this.B, this.C, (ja3) obj3);
        jg1Var.z = (t8e) obj;
        jg1Var.A = (ip6) obj2;
        return jg1Var.x(woi.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0068  */
    /* JADX WARN: Code duplicated, block: B:21:0x0079  */
    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    /* JADX WARN: Code duplicated, block: B:24:0x0086  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a7 A[Catch: Exception -> 0x00fc, CancellationException -> 0x0110, PHI: r2 r12
      0x00a7: PHI (r2v5 ??) = (r2v14 ??), (r2v15 ??) binds: [B:29:0x00a5, B:12:0x003b] A[DONT_GENERATE, DONT_INLINE]
      0x00a7: PHI (r12v20 java.lang.Object) = (r12v18 java.lang.Object), (r12v0 java.lang.Object) binds: [B:29:0x00a5, B:12:0x003b] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0110, Exception -> 0x00fc, blocks: (B:12:0x003b, B:30:0x00a7, B:28:0x008d), top: B:51:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ab A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:35:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fb A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r2v1, types: [ln6] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2, types: [ln6] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object, ln6] */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        ln6 ln6Var;
        j23 j23Var;
        al0 al0Var;
        String strN;
        String strF1;
        String str;
        String str2;
        Object objA;
        t8e t8eVar = this.z;
        ip6 ip6Var = this.A;
        ?? r2 = this.y;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        try {
            switch (r2) {
                case 0:
                    d26.N(obj);
                    this.z = t8eVar;
                    this.A = ip6Var;
                    this.y = (byte) 1;
                    obj = t8eVar.q.a(ip6Var, this);
                    if (obj != jc3Var) {
                        ln6Var = (ln6) obj;
                        if (e77.i(ln6Var.d().e(), qq6.z)) {
                            j23Var = ip6Var.f;
                            al0Var = lg1.a;
                            al0Var.getClass();
                            if (!j23Var.c().containsKey(al0Var)) {
                                strN = ip6Var.c.n("Authorization");
                                if (strN != null) {
                                    strF1 = xcg.f1(strN, "Bearer ");
                                } else {
                                    strF1 = null;
                                }
                                if (this.B || strF1 != null) {
                                    oca ocaVar = oca.t;
                                    a0 a0Var = new a0((byte) 11, ja3Var, (Object) this.C, (Object) strF1);
                                    this.z = t8eVar;
                                    this.A = ip6Var;
                                    this.w = ln6Var;
                                    this.y = (byte) 2;
                                    obj = i53.T(ocaVar, a0Var, this);
                                    r2 = ln6Var;
                                    if (obj != jc3Var) {
                                        str = (String) obj;
                                        if (str == null) {
                                            return r2;
                                        }
                                        this.z = t8eVar;
                                        this.A = ip6Var;
                                        this.w = null;
                                        this.x = str;
                                        this.y = (byte) 5;
                                        if (lg1.a(r2, this) != jc3Var) {
                                            str2 = str;
                                            yb3 yb3Var = this.t;
                                            yb3Var.getClass();
                                            ick.O(yb3Var);
                                            ip6 ip6Var2 = new ip6();
                                            ip6Var2.b(ip6Var);
                                            ip6Var2.c.w("Authorization", "Bearer " + str2);
                                            ip6Var2.f.e(lg1.a, Boolean.TRUE);
                                            this.z = null;
                                            this.A = null;
                                            this.w = null;
                                            this.x = null;
                                            this.y = (byte) 6;
                                            objA = t8eVar.q.a(ip6Var2, this);
                                            if (objA != jc3Var) {
                                                return objA;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return ln6Var;
                    }
                    return jc3Var;
                case 1:
                    d26.N(obj);
                    ln6Var = (ln6) obj;
                    if (e77.i(ln6Var.d().e(), qq6.z)) {
                        j23Var = ip6Var.f;
                        al0Var = lg1.a;
                        al0Var.getClass();
                        if (!j23Var.c().containsKey(al0Var)) {
                            strN = ip6Var.c.n("Authorization");
                            if (strN != null) {
                                strF1 = xcg.f1(strN, "Bearer ");
                            } else {
                                strF1 = null;
                            }
                            if (this.B) {
                            }
                            oca ocaVar2 = oca.t;
                            a0 a0Var2 = new a0((byte) 11, ja3Var, (Object) this.C, (Object) strF1);
                            this.z = t8eVar;
                            this.A = ip6Var;
                            this.w = ln6Var;
                            this.y = (byte) 2;
                            obj = i53.T(ocaVar2, a0Var2, this);
                            r2 = ln6Var;
                            if (obj != jc3Var) {
                                str = (String) obj;
                                if (str == null) {
                                    return r2;
                                }
                                this.z = t8eVar;
                                this.A = ip6Var;
                                this.w = null;
                                this.x = str;
                                this.y = (byte) 5;
                                if (lg1.a(r2, this) != jc3Var) {
                                    str2 = str;
                                    yb3 yb3Var2 = this.t;
                                    yb3Var2.getClass();
                                    ick.O(yb3Var2);
                                    ip6 ip6Var3 = new ip6();
                                    ip6Var3.b(ip6Var);
                                    ip6Var3.c.w("Authorization", "Bearer " + str2);
                                    ip6Var3.f.e(lg1.a, Boolean.TRUE);
                                    this.z = null;
                                    this.A = null;
                                    this.w = null;
                                    this.x = null;
                                    this.y = (byte) 6;
                                    objA = t8eVar.q.a(ip6Var3, this);
                                    if (objA != jc3Var) {
                                        return objA;
                                    }
                                }
                            }
                            return jc3Var;
                        }
                    }
                    return ln6Var;
                case 2:
                    ln6 ln6Var2 = this.w;
                    d26.N(obj);
                    r2 = ln6Var2;
                    str = (String) obj;
                    if (str == null) {
                        return r2;
                    }
                    this.z = t8eVar;
                    this.A = ip6Var;
                    this.w = null;
                    this.x = str;
                    this.y = (byte) 5;
                    if (lg1.a(r2, this) != jc3Var) {
                        str2 = str;
                        yb3 yb3Var3 = this.t;
                        yb3Var3.getClass();
                        ick.O(yb3Var3);
                        ip6 ip6Var4 = new ip6();
                        ip6Var4.b(ip6Var);
                        ip6Var4.c.w("Authorization", "Bearer " + str2);
                        ip6Var4.f.e(lg1.a, Boolean.TRUE);
                        this.z = null;
                        this.A = null;
                        this.w = null;
                        this.x = null;
                        this.y = (byte) 6;
                        objA = t8eVar.q.a(ip6Var4, this);
                        if (objA != jc3Var) {
                            return objA;
                        }
                    }
                    return jc3Var;
                case 3:
                    CancellationException cancellationException = (CancellationException) this.x;
                    d26.N(obj);
                    throw cancellationException;
                case 4:
                    Exception exc = (Exception) this.x;
                    d26.N(obj);
                    throw exc;
                case 5:
                    str2 = (String) this.x;
                    d26.N(obj);
                    yb3 yb3Var4 = this.t;
                    yb3Var4.getClass();
                    ick.O(yb3Var4);
                    ip6 ip6Var5 = new ip6();
                    ip6Var5.b(ip6Var);
                    ip6Var5.c.w("Authorization", "Bearer " + str2);
                    ip6Var5.f.e(lg1.a, Boolean.TRUE);
                    this.z = null;
                    this.A = null;
                    this.w = null;
                    this.x = null;
                    this.y = (byte) 6;
                    objA = t8eVar.q.a(ip6Var5, this);
                    if (objA != jc3Var) {
                        return objA;
                    }
                    return jc3Var;
                case 6:
                    d26.N(obj);
                    return obj;
                default:
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (CancellationException e) {
            this.z = null;
            this.A = null;
            this.w = null;
            this.x = e;
            this.y = (byte) 3;
            if (lg1.a(r2, this) != jc3Var) {
                throw e;
            }
        } catch (Exception e2) {
            this.z = null;
            this.A = null;
            this.w = null;
            this.x = e2;
            this.y = (byte) 4;
            if (lg1.a(r2, this) != jc3Var) {
                throw e2;
            }
        }
    }
}

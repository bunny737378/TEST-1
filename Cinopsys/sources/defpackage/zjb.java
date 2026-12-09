package defpackage;

import android.view.textclassifier.TextClassifier;

/* JADX INFO: loaded from: classes2.dex */
public final class zjb extends ojg implements ut5 {
    public final /* synthetic */ ut5 A;
    public v4a w;
    public bkb x;
    public byte y;
    public final /* synthetic */ bkb z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zjb(bkb bkbVar, ut5 ut5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = bkbVar;
        this.A = ut5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((zjb) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new zjb(this.z, this.A, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009c A[RETURN] */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        bkb bkbVar;
        v4a v4aVar;
        v4a v4aVar2;
        TextClassifier textClassifierH;
        Object objW;
        byte b = this.y;
        yk4 yk4Var = yk4.MILLISECONDS;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        try {
            if (b == 0) {
                d26.N(obj);
                bkbVar = this.z;
                v4aVar = bkbVar.e;
                this.w = v4aVar;
                this.x = bkbVar;
                this.y = (byte) 1;
                if (v4aVar.c(this) != jc3Var) {
                }
                return jc3Var;
            }
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    vm4.h(this.w);
                    d26.N(obj);
                    return obj;
                }
                vm4.h(this.x);
                v4aVar2 = this.w;
                try {
                    d26.N(obj);
                    textClassifierH = vm4.h(obj);
                    v4aVar = v4aVar2;
                    v4aVar.g(null);
                    xw2 xw2Var = uk4.t;
                    long jE0 = bki.e0(200L, yk4Var);
                    yjb yjbVar = new yjb(textClassifierH, this.A, null);
                    this.w = null;
                    this.x = null;
                    this.y = (byte) 3;
                    objW = bv3.W(bf3.g0(jE0), yjbVar, this);
                    if (objW == jc3Var) {
                        return jc3Var;
                    }
                    return objW;
                } catch (Throwable th) {
                    th = th;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            bkbVar = this.x;
            v4a v4aVar3 = this.w;
            d26.N(obj);
            v4aVar = v4aVar3;
            textClassifierH = bkbVar.f;
            if (textClassifierH == null || textClassifierH.isDestroyed()) {
                xw2 xw2Var2 = uk4.t;
                long jE1 = bki.e0(300L, yk4Var);
                tf1 tf1Var = new tf1(bkbVar, ja3Var, (byte) 14);
                this.w = v4aVar;
                this.x = null;
                this.y = (byte) 2;
                Object objW2 = bv3.W(bf3.g0(jE1), tf1Var, this);
                if (objW2 != jc3Var) {
                    v4aVar2 = v4aVar;
                    obj = objW2;
                    textClassifierH = vm4.h(obj);
                    v4aVar = v4aVar2;
                    v4aVar.g(null);
                    xw2 xw2Var3 = uk4.t;
                    long jE2 = bki.e0(200L, yk4Var);
                    yjb yjbVar2 = new yjb(textClassifierH, this.A, null);
                    this.w = null;
                    this.x = null;
                    this.y = (byte) 3;
                    objW = bv3.W(bf3.g0(jE2), yjbVar2, this);
                    if (objW == jc3Var) {
                        return objW;
                    }
                }
            } else {
                v4aVar.g(null);
                xw2 xw2Var4 = uk4.t;
                long jE3 = bki.e0(200L, yk4Var);
                yjb yjbVar3 = new yjb(textClassifierH, this.A, null);
                this.w = null;
                this.x = null;
                this.y = (byte) 3;
                objW = bv3.W(bf3.g0(jE3), yjbVar3, this);
                if (objW == jc3Var) {
                    return objW;
                }
            }
            return jc3Var;
        } catch (Throwable th2) {
            th = th2;
            v4aVar2 = v4aVar;
            v4aVar2.g(null);
            throw th;
        }
    }
}

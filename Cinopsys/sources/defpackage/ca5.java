package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ca5 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ ia5 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ca5(ia5 ia5Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = ia5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((ca5) v((ja3) obj2, Integer.valueOf(((Number) obj).intValue()))).x(woiVar);
            default:
                ((ca5) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3.q;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        ia5 ia5Var = this.y;
        switch (b) {
            case 0:
                return new ca5(ia5Var, ja3Var, (byte) 0);
            default:
                return new ca5(ia5Var, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        int i = 0;
        Object[] objArr = 0;
        ia5 ia5Var = this.y;
        jc3 jc3Var = jc3.q;
        o37 o37Var = null;
        Object[] objArr2 = 0;
        switch (b) {
            case 0:
                boolean z = this.x;
                woi woiVar = woi.a;
                if (!z) {
                    d26.N(obj);
                    gu3 gu3Var = gu3.a;
                    o37 o37VarE = q37.a.e();
                    ve5 ve5VarD = ((oe5) ia5Var.a.q).h.d("festive_themes");
                    a95 a95VarB = b95.b(ve5VarD.b == 0 ? null : ve5VarD.d());
                    vah vahVarJ = gu3.J();
                    o37VarE.getClass();
                    if (a95VarB.a) {
                        List list = a95VarB.b;
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ly1 ly1VarX = zr4.x((ba5) it.next(), vahVarJ);
                            if (ly1VarX != null) {
                                arrayList.add(ly1VarX);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            ly1 ly1Var = (ly1) obj2;
                            vl2.x0(arrayList2, bn1.O(ly1Var.b, ly1Var.c));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        int size2 = arrayList2.size();
                        while (i < size2) {
                            Object obj3 = arrayList2.get(i);
                            i++;
                            if (((o37) obj3).compareTo(o37VarE) > 0) {
                                arrayList3.add(obj3);
                            }
                        }
                        o37Var = (o37) ql2.Z0(arrayList3);
                    }
                    if (o37Var != null) {
                        long jC = o37Var.c(o37VarE);
                        this.x = true;
                        if (bf3.q(jC, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return woiVar;
                }
                if (!z) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ia5Var.f();
                return woiVar;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        d26.N(obj);
                    }
                    return null;
                }
                d26.N(obj);
                n5g n5gVar = ia5Var.f;
                ca5 ca5Var = new ca5(ia5Var, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0);
                n5gVar.getClass();
                this.x = true;
                if (ual.u(n5gVar, ca5Var, this) == jc3Var) {
                    return jc3Var;
                }
                ds.r("SharedFlow never completes, this call should never return.");
                return null;
        }
    }
}

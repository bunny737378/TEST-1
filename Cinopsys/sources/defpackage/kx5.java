package defpackage;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class kx5 extends ojg implements wt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kx5(Object obj, ja3 ja3Var, byte b) {
        super(4, ja3Var);
        this.w = b;
        this.z = obj;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.w;
        byte b2 = 4;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Boolean) obj3).getClass();
                kx5 kx5Var = new kx5(this.z, (ja3) obj4, (byte) 0);
                kx5Var.y = (rc0) obj2;
                return kx5Var.x(woiVar);
            case 1:
                ((Boolean) obj3).getClass();
                kx5 kx5Var2 = new kx5(this.z, (ja3) obj4, (byte) 1);
                kx5Var2.y = (rc0) obj2;
                return kx5Var2.x(woiVar);
            case 2:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                kx5 kx5Var3 = new kx5((int) b2, (ja3) obj4, (byte) 2);
                kx5Var3.y = (wv0) obj;
                kx5Var3.x = zBooleanValue;
                kx5Var3.z = (List) obj3;
                return kx5Var3.x(woiVar);
            case 3:
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                kx5 kx5Var4 = new kx5((int) b2, (ja3) obj4, (byte) 3);
                kx5Var4.y = (List) obj;
                kx5Var4.z = (List) obj2;
                kx5Var4.x = zBooleanValue2;
                return kx5Var4.x(woiVar);
            default:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                kx5 kx5Var5 = new kx5(b2, (ja3) obj4, b2);
                kx5Var5.y = (v4c) obj;
                kx5Var5.x = zBooleanValue3;
                kx5Var5.z = (uh9) obj3;
                return kx5Var5.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    rc0 rc0Var = (rc0) this.y;
                    Bundle bundle = (Bundle) this.z;
                    this.x = true;
                    rc0Var.getClass();
                    Object objF = rc0Var.f(new kc0(bundle), this);
                    if (objF != jc3Var) {
                        objF = woiVar;
                    }
                    if (objF == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    rc0 rc0Var2 = (rc0) this.y;
                    String str = (String) this.z;
                    this.x = true;
                    rc0Var2.getClass();
                    Object objF2 = rc0Var2.f(new jc0(str), this);
                    if (objF2 != jc3Var) {
                        objF2 = woiVar;
                    }
                    if (objF2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 2:
                wv0 wv0Var = (wv0) this.y;
                boolean z3 = this.x;
                List list = (List) this.z;
                d26.N(obj);
                return new iji(wv0Var, Boolean.valueOf(z3), list);
            case 3:
                List list2 = (List) this.y;
                List list3 = (List) this.z;
                boolean z4 = this.x;
                d26.N(obj);
                if (z4) {
                    return null;
                }
                return new k3b(list2, list3);
            default:
                v4c v4cVar = (v4c) this.y;
                boolean z5 = this.x;
                uh9 uh9Var = (uh9) this.z;
                d26.N(obj);
                return new qxe(v4cVar, z5, uh9Var.c, uh9Var.d, uh9Var.e, uh9Var.f, uh9Var.g);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kx5(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}

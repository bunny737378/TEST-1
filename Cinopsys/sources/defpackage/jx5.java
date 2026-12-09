package defpackage;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public final class jx5 extends ojg implements ut5 {
    public final /* synthetic */ hc0 A;
    public final /* synthetic */ p4 B;
    public final /* synthetic */ Bundle C;
    public final /* synthetic */ wt5 D;
    public boolean w;
    public byte x;
    public /* synthetic */ Object y;
    public final /* synthetic */ Context z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx5(Context context, hc0 hc0Var, p4 p4Var, Bundle bundle, wt5 wt5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = context;
        this.A = hc0Var;
        this.B = p4Var;
        this.C = bundle;
        this.D = wt5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((jx5) v((ja3) obj2, (bbe) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        jx5 jx5Var = new jx5(this.z, this.A, this.B, this.C, this.D, ja3Var);
        jx5Var.y = obj;
        return jx5Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008d A[RETURN] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        bbe bbeVar;
        boolean zBooleanValue;
        bbe bbeVar2;
        boolean z;
        Object objN;
        byte b = this.x;
        hc0 hc0Var = this.A;
        Context context = this.z;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            bbe bbeVar3 = (bbe) this.y;
            String strK = dbg.K(hc0Var.a);
            this.y = bbeVar3;
            this.x = (byte) 1;
            Object objA = bbeVar3.a(context, strK, this);
            if (objA != jc3Var) {
                bbeVar = bbeVar3;
                obj = objA;
            }
            return jc3Var;
        }
        if (b == 1) {
            bbeVar = (bbe) this.y;
            d26.N(obj);
        } else {
            if (b != 2) {
                if (b == 3) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = this.w;
            bbeVar2 = (bbe) this.y;
            d26.N(obj);
        }
        zBooleanValue = z;
        bbeVar = bbeVar2;
        rc0 rc0Var = (rc0) bbeVar.a.get(dbg.K(hc0Var.a));
        rc0Var.getClass();
        Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
        this.y = null;
        this.x = (byte) 3;
        objN = this.D.n(bbeVar, rc0Var, boolValueOf, this);
        if (objN == jc3Var) {
            return jc3Var;
        }
        return objN;
        zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            rc0 rc0Var2 = (rc0) bbeVar.a.get(dbg.K(hc0Var.a));
            rc0Var2.getClass();
            Boolean boolValueOf2 = Boolean.valueOf(zBooleanValue);
            this.y = null;
            this.x = (byte) 3;
            objN = this.D.n(bbeVar, rc0Var2, boolValueOf2, this);
            if (objN == jc3Var) {
                return objN;
            }
        } else {
            rc0 rc0Var3 = new rc0(this.B, hc0Var, this.C);
            this.y = bbeVar;
            this.w = zBooleanValue;
            this.x = (byte) 2;
            if (bbeVar.c(context, rc0Var3, this) != jc3Var) {
                bbeVar2 = bbeVar;
                z = zBooleanValue;
                zBooleanValue = z;
                bbeVar = bbeVar2;
                rc0 rc0Var4 = (rc0) bbeVar.a.get(dbg.K(hc0Var.a));
                rc0Var4.getClass();
                Boolean boolValueOf3 = Boolean.valueOf(zBooleanValue);
                this.y = null;
                this.x = (byte) 3;
                objN = this.D.n(bbeVar, rc0Var4, boolValueOf3, this);
                if (objN == jc3Var) {
                    return objN;
                }
            }
        }
        return jc3Var;
    }
}

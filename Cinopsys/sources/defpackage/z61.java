package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z61 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z61(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 2;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                z61 z61Var = new z61(b2, (ja3) obj2, (byte) 0);
                z61Var.x = zBooleanValue;
                return z61Var.x(woiVar);
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                z61 z61Var2 = new z61(b2, (ja3) obj2, (byte) 1);
                z61Var2.x = zBooleanValue2;
                return z61Var2.x(woiVar);
            case 2:
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                z61 z61Var3 = new z61(b2, (ja3) obj2, b2);
                z61Var3.x = zBooleanValue3;
                return z61Var3.x(woiVar);
            case 3:
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                z61 z61Var4 = new z61(b2, (ja3) obj2, (byte) 3);
                z61Var4.x = zBooleanValue4;
                return z61Var4.x(woiVar);
            case 4:
                boolean zBooleanValue5 = ((Boolean) obj).booleanValue();
                z61 z61Var5 = new z61(b2, (ja3) obj2, (byte) 4);
                z61Var5.x = zBooleanValue5;
                return z61Var5.x(woiVar);
            case 5:
                boolean zBooleanValue6 = ((Boolean) obj).booleanValue();
                z61 z61Var6 = new z61(b2, (ja3) obj2, (byte) 5);
                z61Var6.x = zBooleanValue6;
                return z61Var6.x(woiVar);
            case 6:
                boolean zBooleanValue7 = ((Boolean) obj).booleanValue();
                z61 z61Var7 = new z61(b2, (ja3) obj2, (byte) 6);
                z61Var7.x = zBooleanValue7;
                return z61Var7.x(woiVar);
            case 7:
                boolean zBooleanValue8 = ((Boolean) obj).booleanValue();
                z61 z61Var8 = new z61(b2, (ja3) obj2, (byte) 7);
                z61Var8.x = zBooleanValue8;
                return z61Var8.x(woiVar);
            case 8:
                boolean zBooleanValue9 = ((Boolean) obj).booleanValue();
                z61 z61Var9 = new z61(b2, (ja3) obj2, (byte) 8);
                z61Var9.x = zBooleanValue9;
                return z61Var9.x(woiVar);
            case 9:
                return ((z61) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                boolean zBooleanValue10 = ((Boolean) obj).booleanValue();
                z61 z61Var10 = new z61(b2, (ja3) obj2, (byte) 10);
                z61Var10.x = zBooleanValue10;
                return z61Var10.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = 2;
        switch (this.w) {
            case 0:
                z61 z61Var = new z61(b, ja3Var, (byte) 0);
                z61Var.x = ((Boolean) obj).booleanValue();
                return z61Var;
            case 1:
                z61 z61Var2 = new z61(b, ja3Var, (byte) 1);
                z61Var2.x = ((Boolean) obj).booleanValue();
                return z61Var2;
            case 2:
                z61 z61Var3 = new z61(b, ja3Var, b);
                z61Var3.x = ((Boolean) obj).booleanValue();
                return z61Var3;
            case 3:
                z61 z61Var4 = new z61(b, ja3Var, (byte) 3);
                z61Var4.x = ((Boolean) obj).booleanValue();
                return z61Var4;
            case 4:
                z61 z61Var5 = new z61(b, ja3Var, (byte) 4);
                z61Var5.x = ((Boolean) obj).booleanValue();
                return z61Var5;
            case 5:
                z61 z61Var6 = new z61(b, ja3Var, (byte) 5);
                z61Var6.x = ((Boolean) obj).booleanValue();
                return z61Var6;
            case 6:
                z61 z61Var7 = new z61(b, ja3Var, (byte) 6);
                z61Var7.x = ((Boolean) obj).booleanValue();
                return z61Var7;
            case 7:
                z61 z61Var8 = new z61(b, ja3Var, (byte) 7);
                z61Var8.x = ((Boolean) obj).booleanValue();
                return z61Var8;
            case 8:
                z61 z61Var9 = new z61(b, ja3Var, (byte) 8);
                z61Var9.x = ((Boolean) obj).booleanValue();
                return z61Var9;
            case 9:
                return new z61(b, ja3Var, (byte) 9);
            default:
                z61 z61Var10 = new z61(b, ja3Var, (byte) 10);
                z61Var10.x = ((Boolean) obj).booleanValue();
                return z61Var10;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                boolean z = this.x;
                d26.N(obj);
                return Boolean.valueOf(!z);
            case 1:
                boolean z2 = this.x;
                d26.N(obj);
                return Boolean.valueOf(z2);
            case 2:
                boolean z3 = this.x;
                d26.N(obj);
                return Boolean.valueOf(z3);
            case 3:
                boolean z4 = this.x;
                d26.N(obj);
                return Boolean.valueOf(z4);
            case 4:
                boolean z5 = this.x;
                d26.N(obj);
                return Boolean.valueOf(z5);
            case 5:
                boolean z6 = this.x;
                d26.N(obj);
                return Boolean.valueOf(!z6);
            case 6:
                boolean z7 = this.x;
                d26.N(obj);
                return Boolean.valueOf(z7);
            case 7:
                boolean z8 = this.x;
                d26.N(obj);
                return Boolean.valueOf(!z8);
            case 8:
                d26.N(obj);
                return Boolean.valueOf(this.x);
            case 9:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    this.x = true;
                    Object objR = dq4.r(this);
                    jc3 jc3Var = jc3.q;
                    if (objR == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
            default:
                boolean z10 = this.x;
                d26.N(obj);
                return Boolean.valueOf(z10);
        }
    }
}

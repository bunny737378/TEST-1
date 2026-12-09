package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p18 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public /* synthetic */ boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p18() {
        super(3, null);
        this.w = (byte) 4;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 3;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                p18 p18Var = new p18(b2, (ja3) obj3, (byte) 0);
                p18Var.x = (wv0) obj;
                p18Var.y = zBooleanValue;
                return p18Var.x(woiVar);
            case 1:
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                p18 p18Var2 = new p18(b2, (ja3) obj3, (byte) 1);
                p18Var2.x = (wv0) obj;
                p18Var2.y = zBooleanValue2;
                return p18Var2.x(woiVar);
            case 2:
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                p18 p18Var3 = new p18(b2, (ja3) obj3, (byte) 2);
                p18Var3.x = (wv0) obj;
                p18Var3.y = zBooleanValue3;
                return p18Var3.x(woiVar);
            case 3:
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                p18 p18Var4 = new p18(b2, (ja3) obj3, b2);
                p18Var4.x = (wv0) obj;
                p18Var4.y = zBooleanValue4;
                return p18Var4.x(woiVar);
            default:
                boolean zBooleanValue5 = ((Boolean) obj2).booleanValue();
                p18 p18Var5 = new p18(b2, (ja3) obj3, (byte) 4);
                p18Var5.x = (ls9) obj;
                p18Var5.y = zBooleanValue5;
                return p18Var5.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        switch (this.w) {
            case 0:
                wv0 wv0Var = (wv0) this.x;
                boolean z = this.y;
                d26.N(obj);
                return new k3b(wv0Var, Boolean.valueOf(z));
            case 1:
                wv0 wv0Var2 = (wv0) this.x;
                boolean z2 = this.y;
                d26.N(obj);
                return new k3b(wv0Var2, Boolean.valueOf(z2));
            case 2:
                wv0 wv0Var3 = (wv0) this.x;
                boolean z3 = this.y;
                d26.N(obj);
                return new k3b(wv0Var3, Boolean.valueOf(z3));
            case 3:
                wv0 wv0Var4 = (wv0) this.x;
                boolean z4 = this.y;
                d26.N(obj);
                return new k3b(wv0Var4, Boolean.valueOf(z4));
            default:
                ls9 ls9Var = (ls9) this.x;
                boolean z5 = this.y;
                d26.N(obj);
                return new k3b(ls9Var, Boolean.valueOf(z5));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p18(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}

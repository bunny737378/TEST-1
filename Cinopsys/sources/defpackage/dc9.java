package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class dc9 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ Map B;
    public final /* synthetic */ byte C;
    public final /* synthetic */ tb9 D;
    public byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ cd9 y;
    public final /* synthetic */ List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public dc9(int i, int i2, ja3 ja3Var, tb9 tb9Var, cd9 cd9Var, List list, Map map) {
        super(2, ja3Var);
        this.y = cd9Var;
        this.z = list;
        this.A = i;
        this.B = map;
        this.C = i2;
        this.D = tb9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((dc9) v((ja3) obj2, (sg5) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        dc9 dc9Var = new dc9(this.A, this.C, ja3Var, this.D, this.y, this.z, this.B);
        dc9Var.x = obj;
        return dc9Var;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0092  */
    /* JADX WARN: Code duplicated, block: B:27:0x0099  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objT;
        jc3 jc3Var;
        Object objW;
        Map map;
        ut5 cc9Var;
        vt5 ah4Var;
        ba0 ba0Var;
        sg5 sg5Var = (sg5) this.x;
        byte b = this.w;
        byte b2 = 0;
        int i = 3;
        cd9 cd9Var = this.y;
        ja3 ja3Var = null;
        jc3 jc3Var2 = jc3.q;
        if (b != 0) {
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        d26.N(obj);
                        jc3Var = jc3Var2;
                        objW = obj;
                        String str = (String) objW;
                        map = this.B;
                        if (map != null) {
                            cc9Var = new bc9(map, ja3Var, b2);
                        } else {
                            cc9Var = new cc9(cd9Var, ja3Var, b2);
                        }
                        ut5 ut5Var = cc9Var;
                        il8 il8Var = new il8((byte) 18);
                        il8 il8Var2 = new il8((byte) 19);
                        zb9 zb9Var = new zb9(cd9Var, ja3Var, b2);
                        il8 il8Var3 = new il8((byte) 20);
                        dp7 dp7Var = new dp7((byte) 8);
                        yk ykVar = new yk(str, (byte) 27);
                        if (cd9Var.u()) {
                            ah4Var = new ac9(cd9Var, ja3Var, b2);
                        } else {
                            ah4Var = new ah4(i, ja3Var, (byte) 2);
                        }
                        i23 i23Var = cd9Var.v;
                        ba0Var = new ba0(new vc9(this.z, ah4Var, this.A, cd9Var, this.C, ut5Var, il8Var, il8Var2, i23Var, this.D, il8Var3, ykVar, zb9Var, "release_dates", dp7Var, null), (byte) 11);
                        this.x = ja3Var;
                        this.w = (byte) 4;
                        if (ual.y(sg5Var, ba0Var, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else if (b != 4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                d26.N(obj);
            } else {
                d26.N(obj);
                objT = obj;
            }
            return woi.a;
        }
        d26.N(obj);
        this.x = sg5Var;
        this.w = (byte) 1;
        objT = cd9Var.t(this);
        if (objT == jc3Var2) {
            return jc3Var2;
        }
        if (((Boolean) objT).booleanValue()) {
            ba0 ba0Var2 = new ba0(new yc9(this.z, cd9Var, this.A, "movie", new yb9(cd9Var, ja3Var, b2), new il8((byte) 17), null), (byte) 11);
            this.x = null;
            this.w = (byte) 2;
            if (ual.y(sg5Var, ba0Var2, this) == jc3Var2) {
                return jc3Var2;
            }
        } else {
            jc3Var = jc3Var2;
            this.x = sg5Var;
            this.w = (byte) 3;
            objW = v76.W(cd9Var.i, cd9Var.h, this);
            if (objW == jc3Var) {
                return jc3Var;
            }
            String str2 = (String) objW;
            map = this.B;
            if (map != null) {
                cc9Var = new bc9(map, ja3Var, b2);
            } else {
                cc9Var = new cc9(cd9Var, ja3Var, b2);
            }
            ut5 ut5Var2 = cc9Var;
            il8 il8Var4 = new il8((byte) 18);
            il8 il8Var5 = new il8((byte) 19);
            zb9 zb9Var2 = new zb9(cd9Var, ja3Var, b2);
            il8 il8Var6 = new il8((byte) 20);
            dp7 dp7Var2 = new dp7((byte) 8);
            yk ykVar2 = new yk(str2, (byte) 27);
            if (cd9Var.u()) {
                ah4Var = new ac9(cd9Var, ja3Var, b2);
            } else {
                ah4Var = new ah4(i, ja3Var, (byte) 2);
            }
            i23 i23Var2 = cd9Var.v;
            ba0Var = new ba0(new vc9(this.z, ah4Var, this.A, cd9Var, this.C, ut5Var2, il8Var4, il8Var5, i23Var2, this.D, il8Var6, ykVar2, zb9Var2, "release_dates", dp7Var2, null), (byte) 11);
            this.x = ja3Var;
            this.w = (byte) 4;
            if (ual.y(sg5Var, ba0Var, this) == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }
}

package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gle {
    public static final qpb d = new qpb("share_card_language");
    public static final qpb e = new qpb("share_card_accent");
    public final eo3 a;
    public final yj b;
    public final yj c;

    public gle(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new yj(eo3Var.b(), (byte) 27);
        this.c = new yj(eo3Var.b(), (byte) 28);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(tje tjeVar, mje mjeVar, la3 la3Var) {
        yke ykeVar;
        if (la3Var instanceof yke) {
            ykeVar = (yke) la3Var;
            int i = ykeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ykeVar.x = i - Integer.MIN_VALUE;
            } else {
                ykeVar = new yke(this, la3Var);
            }
        } else {
            ykeVar = new yke(this, la3Var);
        }
        Object obj = ykeVar.v;
        int i2 = ykeVar.x;
        if (i2 == 0) {
            d26.N(obj);
            xh xhVar = new xh((Object) mjeVar, (Object) this, (Object) tjeVar, (ja3) null, (byte) 26);
            ykeVar.x = 1;
            Object objE = jn4.E(this.a, xhVar, ykeVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(i4 i4Var, la3 la3Var) {
        zke zkeVar;
        if (la3Var instanceof zke) {
            zkeVar = (zke) la3Var;
            int i = zkeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                zkeVar.x = i - Integer.MIN_VALUE;
            } else {
                zkeVar = new zke(this, la3Var);
            }
        } else {
            zkeVar = new zke(this, la3Var);
        }
        Object obj = zkeVar.v;
        int i2 = zkeVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ale aleVar = new ale(i4Var, ja3Var, (byte) 0);
            zkeVar.x = 1;
            Object objE = jn4.E(this.a, aleVar, zkeVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(kb0 kb0Var, la3 la3Var) {
        ble bleVar;
        if (la3Var instanceof ble) {
            bleVar = (ble) la3Var;
            int i = bleVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                bleVar.x = i - Integer.MIN_VALUE;
            } else {
                bleVar = new ble(this, la3Var);
            }
        } else {
            bleVar = new ble(this, la3Var);
        }
        Object obj = bleVar.v;
        int i2 = bleVar.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(obj);
            ag7 ag7Var = new ag7(kb0Var, ja3Var, b);
            bleVar.x = 1;
            Object objE = jn4.E(this.a, ag7Var, bleVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}

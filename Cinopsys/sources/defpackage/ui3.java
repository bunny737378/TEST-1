package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ui3 {
    public final wv0 a;
    public final mzf b;

    public ui3(wv0 wv0Var, bl3 bl3Var, ate ateVar, da3 da3Var) {
        wv0Var.getClass();
        bl3Var.getClass();
        ateVar.getClass();
        da3Var.getClass();
        this.a = wv0Var;
        ri3 ri3Var = ri3.a;
        ja3 ja3Var = null;
        rg5 rg5VarA0 = leg.a0(new pi3(jn4.D(ateVar.a, new String[]{"shows"}, new tse(2, ja3Var, (byte) 5)), (byte) 0));
        qk3 qk3Var = (qk3) bl3Var.b;
        c83 c83Var = new c83(jn4.D(qk3Var.a, new String[]{"custom_media_images"}, new vi(qk3Var, ja3Var, (byte) 6)), rg5VarA0, new qi3(3, ri3Var, ri3.class, "buildMap", "buildMap(Ljava/util/List;Ljava/util/Set;)Ljava/util/Map;", 4), (byte) 1);
        byte b = 4;
        rg5 rg5VarA1 = leg.a0(new ba0(c83Var, b));
        vdb vdbVar = vdb.v;
        vdbVar.getClass();
        oyc oycVarW = rn3.W(rg5VarA1, da3Var, nqe.a, vdbVar);
        this.b = new mzf();
        ual.Q(new kh5(oycVarW, new vi(this, ja3Var, b), (byte) 2), da3Var);
    }

    public final void a(wh9 wh9Var, int i, String str, gt5 gt5Var) {
        wh9Var.getClass();
        str.getClass();
        ri3 ri3Var = ri3.a;
        String strA = ri3.a(i, wh9Var, str);
        mzf mzfVar = this.b;
        mi3 mi3Var = (mi3) mzfVar.get(strA);
        if (mi3Var == null) {
            mi3Var = new mi3(null, null);
        }
        mi3 mi3Var2 = (mi3) gt5Var.j(mi3Var);
        if (mi3Var2.a == null && mi3Var2.b == null) {
            mzfVar.remove(strA);
        } else {
            mzfVar.put(strA, mi3Var2);
        }
    }
}

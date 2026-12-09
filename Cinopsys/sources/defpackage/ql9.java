package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ql9 {
    public final zsg a;

    public ql9(zsg zsgVar) {
        zsgVar.getClass();
        this.a = zsgVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(wv0 wv0Var, cng cngVar, int i, la3 la3Var) {
        pl9 pl9Var;
        wv0 wv0Var2;
        cng cngVar2;
        int i2;
        wv0 wv0Var3;
        cng cngVar3;
        hng hngVar;
        int i3;
        int iA;
        String strName;
        wv0 wv0Var4;
        wv0 wv0Var5;
        int i4;
        cng cngVar4;
        if (la3Var instanceof pl9) {
            pl9Var = (pl9) la3Var;
            int i5 = pl9Var.B;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                pl9Var.B = i5 - Integer.MIN_VALUE;
            } else {
                pl9Var = new pl9(this, la3Var);
            }
        } else {
            pl9Var = new pl9(this, la3Var);
        }
        pl9 pl9Var2 = pl9Var;
        Object objV = pl9Var2.z;
        int i6 = pl9Var2.B;
        zsg zsgVar = this.a;
        Object obj = jc3.q;
        if (i6 == 0) {
            d26.N(objV);
            pl9Var2.v = wv0Var;
            pl9Var2.w = cngVar;
            pl9Var2.x = i;
            pl9Var2.B = 1;
            if (zsgVar.e(pl9Var2) != obj) {
            }
            return obj;
        }
        if (i6 != 1) {
            if (i6 == 2) {
                cng cngVar5 = pl9Var2.w;
                wv0 wv0Var6 = pl9Var2.v;
                d26.N(objV);
                cngVar3 = cngVar5;
                wv0Var3 = wv0Var6;
                return new ol9(this, wv0Var3, cngVar3, 0, 0);
            }
            if (i6 == 3) {
                int i7 = pl9Var2.x;
                cng cngVar6 = pl9Var2.w;
                wv0Var2 = pl9Var2.v;
                d26.N(objV);
                i2 = i7;
                cngVar2 = cngVar6;
                hngVar = (hng) objV;
                if (hngVar == null && i2 <= hngVar.b() - hngVar.a()) {
                    int iB = hngVar.b();
                    iA = hngVar.a();
                    i3 = iB;
                } else {
                    i3 = i2;
                    iA = 0;
                }
                strName = cngVar2.name();
                pl9Var2.v = wv0Var2;
                pl9Var2.w = cngVar2;
                pl9Var2.x = i2;
                pl9Var2.y = i3;
                pl9Var2.B = 4;
                wv0Var4 = wv0Var2;
                if (this.a.m0(wv0Var4, strName, i3, iA, pl9Var2) != obj) {
                    wv0Var5 = wv0Var4;
                    i4 = i3;
                    cngVar4 = cngVar2;
                }
                return obj;
            }
            if (i6 != 4) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i8 = pl9Var2.y;
            i2 = pl9Var2.x;
            cng cngVar7 = pl9Var2.w;
            wv0 wv0Var7 = pl9Var2.v;
            d26.N(objV);
            i4 = i8;
            cngVar4 = cngVar7;
            wv0Var5 = wv0Var7;
            return new ol9(this, wv0Var5, cngVar4, i4, i4 - i2);
        }
        i = pl9Var2.x;
        cngVar = pl9Var2.w;
        wv0Var = pl9Var2.v;
        d26.N(objV);
        if (i <= 0) {
            pl9Var2.v = wv0Var;
            pl9Var2.w = cngVar;
            pl9Var2.x = i;
            pl9Var2.B = 2;
            if (b(wv0Var, cngVar, pl9Var2) != obj) {
                wv0Var3 = wv0Var;
                cngVar3 = cngVar;
                return new ol9(this, wv0Var3, cngVar3, 0, 0);
            }
        } else {
            String strName2 = cngVar.name();
            pl9Var2.v = wv0Var;
            pl9Var2.w = cngVar;
            pl9Var2.x = i;
            pl9Var2.B = 3;
            objV = bf3.v(new zp2(zsgVar.a.b(), zsgVar, wv0Var, strName2), pl9Var2);
            if (objV != obj) {
                int i9 = i;
                wv0Var2 = wv0Var;
                cngVar2 = cngVar;
                i2 = i9;
                hngVar = (hng) objV;
                if (hngVar == null && i2 <= hngVar.b() - hngVar.a()) {
                    int iB2 = hngVar.b();
                    iA = hngVar.a();
                    i3 = iB2;
                } else {
                    i3 = i2;
                    iA = 0;
                }
                strName = cngVar2.name();
                pl9Var2.v = wv0Var2;
                pl9Var2.w = cngVar2;
                pl9Var2.x = i2;
                pl9Var2.y = i3;
                pl9Var2.B = 4;
                wv0Var4 = wv0Var2;
                if (this.a.m0(wv0Var4, strName, i3, iA, pl9Var2) != obj) {
                    wv0Var5 = wv0Var4;
                    i4 = i3;
                    cngVar4 = cngVar2;
                    return new ol9(this, wv0Var5, cngVar4, i4, i4 - i2);
                }
            }
        }
        return obj;
    }

    public final Object b(wv0 wv0Var, cng cngVar, la3 la3Var) {
        Object objH = this.a.h(wv0Var, cngVar.name(), la3Var);
        return objH == jc3.q ? objH : woi.a;
    }
}

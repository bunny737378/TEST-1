package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tbl extends gok {
    private static final tbl zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        tbl tblVar = new tbl();
        zzf = tblVar;
        gok.o(tbl.class, tblVar);
    }

    public static rbl t() {
        return (rbl) zzf.j();
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new tbl();
        }
        if (i2 == 4) {
            return new rbl(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(tbl.class);
    }

    public final /* synthetic */ void u(int i) {
        this.zzd = i - 2;
        this.zzb |= 1;
    }

    public final void v(int i) {
        if (i != 1) {
            this.zze = i - 2;
            this.zzb |= 2;
        } else {
            byte[] bArr = qok.a;
            ds.i("Can't get the number of an unknown enum value.");
        }
    }
}

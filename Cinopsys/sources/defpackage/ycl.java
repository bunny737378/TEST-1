package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ycl extends gok {
    private static final ycl zzf;
    private int zzb;
    private ucl zzd;
    private vcl zze;

    static {
        ycl yclVar = new ycl();
        zzf = yclVar;
        gok.o(ycl.class, yclVar);
    }

    public static ycl v(byte[] bArr, aok aokVar) {
        return (ycl) gok.e(zzf, bArr, aokVar);
    }

    public static xcl w() {
        return (xcl) zzf.j();
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i2 == 3) {
            return new ycl();
        }
        if (i2 == 4) {
            return new xcl(zzf);
        }
        if (i2 == 5) {
            return zzf;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(ycl.class);
    }

    public final ucl t() {
        ucl uclVar = this.zzd;
        return uclVar == null ? ucl.J() : uclVar;
    }

    public final vcl u() {
        vcl vclVar = this.zze;
        return vclVar == null ? vcl.t() : vclVar;
    }

    public final /* synthetic */ void x(ucl uclVar) {
        this.zzd = uclVar;
        this.zzb |= 1;
    }
}

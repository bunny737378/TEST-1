package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vcl extends gok {
    private static final vcl zzo;
    private int zzb;
    private boolean zze;
    private sok zzg;
    private sok zzh;
    private nok zzi;
    private wcl zzj;
    private boolean zzk;
    private boolean zzl;
    private scl zzm;
    private boolean zzn;
    private onk zzd = onk.t;
    private String zzf = "";

    static {
        vcl vclVar = new vcl();
        zzo = vclVar;
        gok.o(vcl.class, vclVar);
    }

    public vcl() {
        kpk kpkVar = kpk.w;
        this.zzg = kpkVar;
        this.zzh = kpkVar;
        this.zzi = hok.w;
    }

    public static vcl t() {
        return zzo;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzo, "\u0004\u000b\u0000\u0001\u0001\r\u000b\u0000\u0003\u0000\u0001ည\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004\u001a\u0005\u001a\u0007ࠬ\bဉ\u0003\nဇ\u0004\u000bဇ\u0005\fဉ\u0006\rဇ\u0007", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", dnk.a, "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i2 == 3) {
            return new vcl();
        }
        if (i2 == 4) {
            return new c3l(zzo);
        }
        if (i2 == 5) {
            return zzo;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(vcl.class);
    }
}

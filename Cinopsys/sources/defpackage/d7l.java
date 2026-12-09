package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d7l extends gok {
    private static final d7l zzh;
    private int zzb;
    private sok zzd;
    private sok zze;
    private sok zzf;
    private long zzg;

    static {
        d7l d7lVar = new d7l();
        zzh = d7lVar;
        gok.o(d7l.class, d7lVar);
    }

    public d7l() {
        kpk kpkVar = kpk.w;
        this.zzd = kpkVar;
        this.zze = kpkVar;
        this.zzf = kpkVar;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzh, "\u0004\u0004\u0000\u0001\u0004\u0007\u0004\u0000\u0003\u0000\u0004\u001a\u0005\u001a\u0006\u001b\u0007ဂ\u0000", new Object[]{"zzb", "zzd", "zze", "zzf", o5l.class, "zzg"});
        }
        if (i2 == 3) {
            return new d7l();
        }
        if (i2 == 4) {
            return new c3l(zzh);
        }
        if (i2 == 5) {
            return zzh;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(d7l.class);
    }
}

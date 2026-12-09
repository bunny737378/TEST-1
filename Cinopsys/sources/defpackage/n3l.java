package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n3l extends gok {
    private static final n3l zzh;
    private int zzb;
    private int zzd;
    private boolean zzf;
    private String zze = "";
    private sok zzg = kpk.w;

    static {
        n3l n3lVar = new n3l();
        zzh = n3lVar;
        gok.o(n3l.class, n3lVar);
    }

    public static n3l A() {
        return zzh;
    }

    public final int B() {
        int i;
        switch (this.zzd) {
            case 0:
                i = 1;
                break;
            case 1:
                i = 2;
                break;
            case 2:
                i = 3;
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 5;
                break;
            case 5:
                i = 6;
                break;
            case 6:
                i = 7;
                break;
            default:
                i = 0;
                break;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzh, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zzb", "zzd", d3l.c, "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new n3l();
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
        return gok.m(n3l.class);
    }

    public final boolean t() {
        return (this.zzb & 1) != 0;
    }

    public final boolean u() {
        return (this.zzb & 2) != 0;
    }

    public final String v() {
        return this.zze;
    }

    public final boolean w() {
        return (this.zzb & 4) != 0;
    }

    public final boolean x() {
        return this.zzf;
    }

    public final sok y() {
        return this.zzg;
    }

    public final int z() {
        return this.zzg.size();
    }
}

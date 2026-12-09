package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ubl extends gok {
    private static final ubl zzg;
    private int zzb;
    private tbl zze;
    private String zzd = "";
    private String zzf = "";

    static {
        ubl ublVar = new ubl();
        zzg = ublVar;
        gok.o(ubl.class, ublVar);
    }

    public static qbl u() {
        return (qbl) zzg.j();
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzg, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဉ\u0001\u0003ဈ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new ubl();
        }
        if (i2 == 4) {
            return new qbl(zzg);
        }
        if (i2 == 5) {
            return zzg;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(ubl.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final /* synthetic */ void v(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void w(tbl tblVar) {
        this.zze = tblVar;
        this.zzb |= 2;
    }

    public final /* synthetic */ void x(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 4;
        this.zzf = str;
    }
}

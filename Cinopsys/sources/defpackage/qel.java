package defpackage;

import java.io.FileInputStream;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class qel extends gok {
    private static final qel zzi;
    private int zzb;
    private long zzg;
    private String zzd = "";
    private onk zze = onk.t;
    private String zzf = "";
    private sok zzh = kpk.w;

    static {
        qel qelVar = new qel();
        zzi = qelVar;
        gok.o(qel.class, qelVar);
    }

    public static pel A() {
        return (pel) zzi.j();
    }

    public static qel B() {
        return zzi;
    }

    public static qel z(FileInputStream fileInputStream, aok aokVar) throws vok {
        gok gokVarD = gok.d(zzi, gj2.G(fileInputStream), aokVar);
        gok.r(gokVarD);
        return (qel) gokVarD;
    }

    public final /* synthetic */ void C(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 1;
        this.zzd = str;
    }

    public final /* synthetic */ void D(onk onkVar) {
        Objects.requireNonNull(onkVar);
        this.zzb |= 2;
        this.zze = onkVar;
    }

    public final /* synthetic */ void E(String str) {
        Objects.requireNonNull(str);
        this.zzb |= 4;
        this.zzf = str;
    }

    public final /* synthetic */ void F(long j) {
        this.zzb |= 8;
        this.zzg = j;
    }

    public final void G(sel selVar) {
        sok sokVarN = this.zzh;
        if (!((jnk) sokVarN).q) {
            sokVarN = sokVarN.n(sokVarN.size() << 1);
            this.zzh = sokVarN;
        }
        sokVarN.add(selVar);
    }

    @Override // defpackage.gok
    public final Object s(int i) {
        int i2 = i - 1;
        if (i2 == 2) {
            return new lpk(zzi, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005\u001b", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", sel.class});
        }
        if (i2 == 3) {
            return new qel();
        }
        if (i2 == 4) {
            return new pel();
        }
        if (i2 == 5) {
            return zzi;
        }
        if (i2 != 6) {
            return null;
        }
        return gok.m(qel.class);
    }

    public final String t() {
        return this.zzd;
    }

    public final onk u() {
        return this.zze;
    }

    public final String v() {
        return this.zzf;
    }

    public final long w() {
        return this.zzg;
    }

    public final sok x() {
        return this.zzh;
    }

    public final int y() {
        return this.zzh.size();
    }
}

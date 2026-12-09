package defpackage;

import android.os.StatFs;
import j$.time.format.DateTimeFormatterBuilder;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class avi implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ avi(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        switch (this.q) {
            case 0:
                vc0 vc0Var = new vc0((byte) 0);
                k1b k1bVar = k1b.t;
                vc0Var.c(new p2f(new je1(new hvi(k1bVar))));
                vc0Var.c(new je1(new evi(k1bVar)));
                return new zui(new zu1(vc0Var.b));
            case 1:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffsetId().toFormatter();
            case 2:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffset("+HHmmss", "Z").toFormatter();
            case 3:
                return new DateTimeFormatterBuilder().parseCaseInsensitive().appendOffset("+HHMM", "+0000").toFormatter();
            case 4:
                wc7 wc7Var = mb5.q;
                p6b p6bVarE = mb5.t.e("coil3_disk_cache");
                long jV = 10485760;
                try {
                    File file = p6bVarE.toFile();
                    file.mkdir();
                    StatFs statFs = new StatFs(file.getAbsolutePath());
                    jV = zsk.v((long) (0.02d * statFs.getBlockSizeLong() * statFs.getBlockCountLong()), 10485760L, 262144000L);
                    break;
                } catch (Exception unused) {
                }
                return new xyc(jV, wc7Var, p6bVarE);
            case 5:
                return woi.a;
            case 6:
                return new le0(ny2.Companion.serializer(b6b.a));
            case 7:
                q3j[] q3jVarArrValues = q3j.values();
                q3jVarArrValues.getClass();
                return new xs4("com.cinopsys.movieshows.domain.sharecard.WatchedKind", (Enum[]) q3jVarArrValues);
            case 8:
                return new le0(j3j.a);
            case 9:
                return new le0(y3j.a);
            case 10:
                return new aw7(ocg.a, x8j.a);
            case 11:
                return new le0(r8j.a);
            case 12:
                return new bka(ny2.Companion.serializer(e6b.a));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ocg ocgVar = ocg.a;
                return new aw7(ocgVar, ocgVar);
            case 14:
                return new aw7(ocg.a, new le0(ecj.a));
            case 15:
                return new aw7(ocg.a, new le0(acj.a));
            case 16:
                return new le0(p2k.a);
            case 17:
                return new le0(p2k.a);
            case 18:
                return new le0(p2k.a);
            case 19:
                return new le0(ahj.a);
            case 20:
                return new le0(ocg.a);
            case 21:
                return new le0(gij.a);
            case 22:
                return new le0(kjj.a);
            case 23:
                return new le0(nlj.a);
            case 24:
                return new le0(umj.a);
            case 25:
                return new le0(cuj.a);
            case 26:
                return new aw7(ocg.a, y47.a);
            case 27:
                ocg ocgVar2 = ocg.a;
                return new aw7(ocgVar2, new aw7(ocgVar2, y47.a));
            case 28:
                return new le0(ocg.a);
            default:
                return new le0(jij.a);
        }
    }
}

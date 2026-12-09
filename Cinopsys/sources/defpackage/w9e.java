package defpackage;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w9e implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ w9e(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        switch (this.q) {
            case 0:
                try {
                    return i53.P(d9e.Z(d9e.O(Arrays.asList(new tw5()).iterator())));
                } catch (Throwable th) {
                    throw new ServiceConfigurationError(th.getMessage(), th);
                }
            case 1:
                return new aw7(ocg.a, dsb.a);
            case 2:
                return new xs4("com.cinopsys.movieshows.ui.navigation.SettingsKey", pge.INSTANCE, new Annotation[0]);
            case 3:
                return new jje();
            case 4:
            case 5:
                return null;
            case 6:
                return bn1.Y().toString();
            case 7:
                return bf3.a(1.0f);
            case 8:
                return bf3.a(1.0f);
            case 9:
                return new yz(new r47(0L), ick.o, (Object) null, 12);
            case 10:
                return new yz(new wl2(0L), new zji(ee2.M, new uo1(in2.e, (byte) 1)), (Object) null, 12);
            case 11:
                return new yz(new yfi(v7h.I(0.5f, 0.5f)), qr4.c, (Object) null, 12);
            case 12:
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new ey3();
            case 14:
                return new le0(ocg.a);
            case 15:
                return new s9g();
            case 16:
                return new xs4("com.cinopsys.movieshows.ui.navigation.StreamingServicesKey", xbg.INSTANCE, new Annotation[0]);
            case 17:
                return new cf4(0.0f);
            case 18:
                th9[] th9VarArrValues = th9.values();
                th9VarArrValues.getClass();
                return new xs4("com.cinopsys.movieshows.ui.screens.progress.MediaTab", (Enum[]) th9VarArrValues);
            case 19:
                a1a[] a1aVarArrValues = a1a.values();
                a1aVarArrValues.getClass();
                return new xs4("com.cinopsys.movieshows.ui.screens.progress.MovieSubTab", (Enum[]) a1aVarArrValues);
            case 20:
                i1f[] i1fVarArrValues = i1f.values();
                i1fVarArrValues.getClass();
                return new xs4("com.cinopsys.movieshows.ui.screens.progress.ShowSubTab", (Enum[]) i1fVarArrValues);
            case 21:
                return xki.a;
            case 22:
                return py3.a();
            case 23:
                return p6h.d;
            case 24:
            case 25:
                return null;
            case 26:
                return new neg((byte) 27);
            case 27:
                return new neg((byte) 26);
            case 28:
                return new neg((byte) 26);
            default:
                return new le0(ocg.a);
        }
    }
}

package defpackage;

import com.cinopsys.movieshows.MainActivity;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class za7 implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ za7(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return nb7.a.e();
            case 1:
                return kb7.b;
            case 2:
                return sb7.b;
            case 3:
                return la7.b;
            case 4:
                return new ci7(3);
            case 5:
                return null;
            case 6:
                return bj0.a;
            case 7:
                return null;
            case 8:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present");
            case 9:
                throw new IllegalStateException("Unexpected access to LocalNavAnimatedContentScope. You should only access LocalNavAnimatedContentScope inside a NavEntry passed to NavDisplay. AnimatedContentScope in OverlayScenes are no-op.");
            case 10:
                return new n08((byte) 23);
            case 11:
                return ouc.c;
            case 12:
                zk4 zk4Var = xc8.a;
                return xe8.P;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                throw new IllegalStateException("CompositionLocal LocalSavedStateRegistryOwner not present");
            case 14:
                zk4 zk4Var2 = zc8.a;
                return a3g.f;
            case 15:
                return new ci7(2);
            case 16:
                int i = MainActivity.M0;
                return tl8.B(Boolean.FALSE);
            case 17:
                return Boolean.FALSE;
            case 18:
                return new pl8(dn2.f(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 65535), new vki(), new jje(), ht9.a);
            case 19:
                throw new IllegalStateException("No MediaStatusStore provided");
            case 20:
                throw new IllegalStateException("LocalNavigationDataStore not provided");
            case 21:
                wh9[] wh9VarArrValues = wh9.values();
                wh9VarArrValues.getClass();
                return new xs4("com.cinopsys.movieshows.core.database.entity.MediaType", (Enum[]) wh9VarArrValues);
            case 22:
                return new xs4("com.cinopsys.movieshows.ui.navigation.MemoriesKey", ii9.INSTANCE, new Annotation[0]);
            case 23:
                throw new IllegalStateException("No MetroViewModelFactory registered");
            case 24:
                return new xs4("com.cinopsys.movieshows.ui.navigation.MyCommentsKey", x4a.INSTANCE, new Annotation[0]);
            case 25:
            case 26:
            case 27:
                return woiVar;
            case 28:
                return x8a.b;
            default:
                return vu1.a;
        }
    }
}

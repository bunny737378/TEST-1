package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class np2 implements et5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ np2(byte b) {
        this.q = b;
    }

    @Override // defpackage.et5
    public final Object b() {
        Class<?> returnType;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return null;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                return woiVar;
            case 6:
                return new ci7(2);
            case 7:
                throw new IllegalStateException("CompositionLocal LocalOwner not present".toString());
            case 8:
                throw tb2.f("Unexpected call to default provider");
            case 9:
                return new xs4("com.cinopsys.movieshows.ui.navigation.ContentTypesKey", d93.INSTANCE, new Annotation[0]);
            case 10:
                return woiVar;
            case 11:
                throw new IllegalStateException("No CustomImageStore provided");
            case 12:
                ae0 ae0Var = dt3.b;
                as3 as3Var = new as3((byte) 19);
                ae0Var.getClass();
                return ae0.f(as3Var);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return null;
            case 14:
                return "storefrontCacheKey";
            case 15:
                return "initialStorefrontLoadTrackedCacheKey";
            case 16:
                return new xs4("com.cinopsys.movieshows.ui.navigation.DiscoverCalendarKey", x84.INSTANCE, new Annotation[0]);
            case 17:
                return nf7.a("io.ktor.client.plugins.SaveBody");
            case 18:
                return Boolean.TRUE;
            case 19:
                return null;
            case 20:
                return new xs4("com.cinopsys.movieshows.ui.navigation.FollowRequestsKey", bl5.INSTANCE, new Annotation[0]);
            case 21:
                return new xs4("com.cinopsys.movieshows.ui.navigation.FollowedPeopleKey", km5.INSTANCE, new Annotation[0]);
            case 22:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 23:
                try {
                    Method method = (Method) rr5.v.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case 24:
                return new xs4("com.cinopsys.movieshows.ui.navigation.FriendActivityKey", cs5.INSTANCE, new Annotation[0]);
            case 25:
                h9j[] h9jVarArrValues = h9j.values();
                h9jVarArrValues.getClass();
                return new xs4("io.ktor.util.date.WeekDay", (Enum[]) h9jVarArrValues);
            case 26:
                as9[] as9VarArrValues = as9.values();
                as9VarArrValues.getClass();
                return new xs4("io.ktor.util.date.Month", (Enum[]) as9VarArrValues);
            case 27:
                return new ey5(15, false);
            case 28:
                n81.c();
                return new a16(n81.a(xe8.s(false)));
            default:
                n81.c();
                return new a16(n81.a(xe8.s(true)));
        }
    }
}

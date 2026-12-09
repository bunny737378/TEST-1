package defpackage;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class q97 {
    public static final /* synthetic */ hd7[] d = {new qfc(q97.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;")};
    public final String a;
    public final ThreadLocal b;
    public final eo3 c;

    public q97(Context context, String str) {
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        final byte b = 0;
        final byte b2 = 1;
        this.c = i53.I(str, new vgl((Object) new gt5(this) { // from class: p97
            public final /* synthetic */ q97 t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b3 = b;
                q97 q97Var = this.t;
                switch (b3) {
                    case 0:
                        rc3 rc3Var = (rc3) obj;
                        rc3Var.getClass();
                        Log.w(r1d.a(q97.class).d(), "CorruptionException in " + q97Var.a + " DataStore running in process " + Process.myPid(), rc3Var);
                        return new t3a(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = q97Var.a;
                        LinkedHashSet linkedHashSet = ope.a;
                        linkedHashSet.getClass();
                        return bn1.N(new npe(context2, str2, ppe.a, new vi(linkedHashSet, null, (byte) 18), new qw0(3, null, (byte) 10)));
                }
            }
        }, (byte) 23), new gt5(this) { // from class: p97
            public final /* synthetic */ q97 t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b3 = b2;
                q97 q97Var = this.t;
                switch (b3) {
                    case 0:
                        rc3 rc3Var = (rc3) obj;
                        rc3Var.getClass();
                        Log.w(r1d.a(q97.class).d(), "CorruptionException in " + q97Var.a + " DataStore running in process " + Process.myPid(), rc3Var);
                        return new t3a(true);
                    default:
                        Context context2 = (Context) obj;
                        context2.getClass();
                        String str2 = q97Var.a;
                        LinkedHashSet linkedHashSet = ope.a;
                        linkedHashSet.getClass();
                        return bn1.N(new npe(context2, str2, ppe.a, new vi(linkedHashSet, null, (byte) 18), new qw0(3, null, (byte) 10)));
                }
            }
        }, 8).a(context, d[0]);
    }
}

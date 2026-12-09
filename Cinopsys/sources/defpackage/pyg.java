package defpackage;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class pyg implements Iterable {
    public final ArrayList q = new ArrayList();
    public final y60 t;

    public pyg(y60 y60Var) {
        this.t = y60Var;
    }

    public static pyg d(y60 y60Var) {
        return new pyg(y60Var);
    }

    public final void b(y60 y60Var) {
        Intent intentZ = e77.z(y60Var);
        if (intentZ == null) {
            intentZ = e77.z(y60Var);
        }
        if (intentZ != null) {
            ComponentName component = intentZ.getComponent();
            y60 y60Var2 = this.t;
            if (component == null) {
                component = intentZ.resolveActivity(y60Var2.getPackageManager());
            }
            ArrayList arrayList = this.q;
            int size = arrayList.size();
            try {
                for (Intent intentA = e77.A(y60Var2, component); intentA != null; intentA = e77.A(y60Var2, intentA.getComponent())) {
                    arrayList.add(size, intentA);
                }
                arrayList.add(intentZ);
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e);
            }
        }
    }

    public final void e() {
        ArrayList arrayList = this.q;
        if (arrayList.isEmpty()) {
            ds.r("No intents added to TaskStackBuilder; cannot startActivities");
            return;
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        this.t.startActivities(intentArr, null);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.q.iterator();
    }
}

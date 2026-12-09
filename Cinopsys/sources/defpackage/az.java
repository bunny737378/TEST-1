package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class az {
    public final /* synthetic */ byte a;

    public /* synthetic */ az(byte b) {
        this.a = b;
    }

    public final ksi a(Object obj, yra yraVar) {
        switch (this.a) {
            case 0:
                return c2i.A((Uri) obj);
            case 1:
                return ul8.i(((File) obj).getPath());
            case 2:
                return ul8.i(((p6b) obj).q.s());
            case 3:
                int iIntValue = ((Number) obj).intValue();
                Context context = yraVar.a;
                try {
                    if (context.getResources().getResourceEntryName(iIntValue) != null) {
                        return ul8.d0("android.resource://" + context.getPackageName() + "/" + iIntValue);
                    }
                } catch (Resources.NotFoundException unused) {
                }
                return null;
            default:
                return ul8.d0((String) obj);
        }
    }
}

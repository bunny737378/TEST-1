package defpackage;

import android.graphics.Bitmap;
import android.util.LruCache;

/* JADX INFO: loaded from: classes2.dex */
public final class s81 extends LruCache {
    @Override // android.util.LruCache
    public final int sizeOf(Object obj, Object obj2) {
        rt6 rt6Var = (rt6) obj2;
        ((r81) obj).getClass();
        rt6Var.getClass();
        Bitmap bitmap = ((hv) rt6Var).a;
        return (bitmap.getHeight() * bitmap.getWidth()) << 2;
    }
}

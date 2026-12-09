package defpackage;

import java.lang.reflect.Field;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public final class vpi implements PrivilegedExceptionAction {
    public final /* synthetic */ byte a;

    public /* synthetic */ vpi(byte b) {
        this.a = b;
    }

    @Override // java.security.PrivilegedExceptionAction
    public final Object run() throws IllegalAccessException {
        switch (this.a) {
            case 0:
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                return null;
            default:
                return yvk.Y();
        }
    }
}

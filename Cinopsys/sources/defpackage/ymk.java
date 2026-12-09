package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ymk {
    public static final String[] a = {"com.google.common.flogger.util.StackWalkerStackGetter", "com.google.common.flogger.util.JavaLangAccessStackGetter"};
    public static final ank b;

    static {
        ank ankVar;
        for (int i = 0; i < 2; i++) {
            ankVar = null;
            try {
                ankVar = (ank) Class.forName(a[i]).asSubclass(ank.class).getDeclaredConstructor(null).newInstance(null);
            } catch (Throwable unused) {
            }
            if (ankVar != null) {
                b = ankVar;
            }
        }
        ankVar = new ank();
        b = ankVar;
    }

    public static StackTraceElement[] a(int i) {
        if (i <= 0 && i != -1) {
            ds.i("invalid maximum depth: 0");
            return null;
        }
        b.getClass();
        if (!(i == -1 || i > 0)) {
            ds.i("maxDepth must be > 0 or -1");
            return null;
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        String name = tgl.class.getName();
        int i2 = 3;
        boolean z = false;
        while (true) {
            if (i2 >= stackTrace.length) {
                i2 = -1;
                break;
            }
            if (!stackTrace[i2].getClassName().equals(name)) {
                if (z) {
                    break;
                }
            } else {
                z = true;
            }
            i2++;
        }
        if (i2 == -1) {
            return new StackTraceElement[0];
        }
        int length = stackTrace.length - i2;
        if (i <= 0 || i >= length) {
            i = length;
        }
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[i];
        System.arraycopy(stackTrace, i2, stackTraceElementArr, 0, i);
        return stackTraceElementArr;
    }
}

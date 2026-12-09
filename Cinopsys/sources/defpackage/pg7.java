package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class pg7 {
    public static final ArrayList a = new ArrayList();
    public static int b;

    public static xv a(int i, float f) {
        int i2 = b;
        ArrayList arrayList = a;
        if (i2 == arrayList.size()) {
            arrayList.add(d26.c());
        }
        int i3 = b;
        b = i3 + 1;
        Object obj = arrayList.get(i3);
        xv xvVar = (xv) obj;
        xvVar.d(f);
        xvVar.e(i);
        obj.getClass();
        return (xv) obj;
    }

    public static void b() {
        b--;
    }
}

package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class eh0 {
    public final char a;
    public final ArrayList b;

    /* JADX WARN: Multi-variable type inference failed */
    public eh0(char c, List list, ArrayList arrayList) {
        this.a = c;
        this.b = arrayList;
        eh0[] eh0VarArr = new eh0[256];
        for (int i = 0; i < 256; i++) {
            ArrayList arrayList2 = this.b;
            int size = arrayList2.size();
            Object obj = null;
            boolean z = false;
            int i2 = 0;
            Object obj2 = null;
            while (true) {
                if (i2 >= size) {
                    if (!z) {
                        break;
                    }
                    obj = obj2;
                    break;
                } else {
                    Object obj3 = arrayList2.get(i2);
                    i2++;
                    if (((eh0) obj3).a == i) {
                        if (z) {
                            break;
                        }
                        z = true;
                        obj2 = obj3;
                    }
                }
            }
            eh0VarArr[i] = obj;
        }
    }
}

package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class ec4 {
    public final String a;
    public final long[] b = new long[2];
    public final ArrayList c = new ArrayList(2);
    public final ArrayList d = new ArrayList(2);
    public boolean e;
    public boolean f;
    public bc4 g;
    public int h;
    public final /* synthetic */ lc4 i;

    public ec4(lc4 lc4Var, String str) {
        this.i = lc4Var;
        this.a = str;
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i = 0; i < 2; i++) {
            sb.append(i);
            this.c.add(this.i.q.e(sb.toString()));
            sb.append(".tmp");
            this.d.add(this.i.q.e(sb.toString()));
            sb.setLength(length);
        }
    }

    public final gc4 a() {
        if (!this.e || this.g != null || this.f) {
            return null;
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            lc4 lc4Var = this.i;
            if (i >= size) {
                this.h++;
                return new gc4(lc4Var, this);
            }
            if (!lc4Var.I.p((p6b) arrayList.get(i))) {
                try {
                    lc4Var.w(this);
                } catch (IOException unused) {
                }
                return null;
            }
            i++;
        }
    }
}

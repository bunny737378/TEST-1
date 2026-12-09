package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class dc4 {
    public final String a;
    public final long[] b;
    public final ArrayList c;
    public final ArrayList d;
    public boolean e;
    public boolean f;
    public bc4 g;
    public int h;
    public long i;
    public final /* synthetic */ kc4 j;

    public dc4(kc4 kc4Var, String str) {
        str.getClass();
        this.j = kc4Var;
        this.a = str;
        kc4Var.getClass();
        this.b = new long[2];
        this.c = new ArrayList();
        this.d = new ArrayList();
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i = 0; i < 2; i++) {
            sb.append(i);
            this.c.add(this.j.q.e(sb.toString()));
            sb.append(".tmp");
            this.d.add(this.j.q.e(sb.toString()));
            sb.setLength(length);
        }
    }

    public final fc4 a() {
        TimeZone timeZone = ohk.a;
        if (!this.e) {
            return null;
        }
        kc4 kc4Var = this.j;
        if (!kc4Var.D && (this.g != null || this.f)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        long[] jArr = (long[]) this.b.clone();
        int i = 0;
        for (int i2 = 0; i2 < 2; i2++) {
            try {
                l1g l1gVarE = kc4Var.t.E((p6b) this.c.get(i2));
                if (!kc4Var.D) {
                    this.h++;
                    l1gVarE = new cc4(l1gVarE, kc4Var, this);
                }
                arrayList.add(l1gVarE);
            } catch (FileNotFoundException unused) {
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    mhk.b((l1g) obj);
                }
                try {
                    kc4Var.z(this);
                    return null;
                } catch (IOException unused2) {
                    return null;
                }
            }
        }
        return new fc4(this.j, this.a, this.i, arrayList, jArr);
    }
}

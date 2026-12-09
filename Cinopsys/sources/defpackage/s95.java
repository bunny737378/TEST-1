package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class s95 {
    public final long a;
    public long b = Long.MIN_VALUE;
    public final ArrayList c;

    public s95(int i, long j) {
        this.a = j;
        qi qiVarE = ihk.e((((long) i) * 7919) + 13);
        ArrayList arrayList = new ArrayList(18);
        for (int i2 = 0; i2 < 18; i2++) {
            arrayList.add(new r95((((((Number) qiVarE.b()).floatValue() + ((Number) qiVarE.b()).floatValue()) - 1.0f) * 3.1415927f) - 1.5707964f, (((Number) qiVarE.b()).floatValue() * 170.0f) + 90.0f, (((Number) qiVarE.b()).floatValue() * 9.0f) + 9.0f, (((Number) qiVarE.b()).floatValue() - 0.5f) * 540.0f));
        }
        this.c = arrayList;
    }
}

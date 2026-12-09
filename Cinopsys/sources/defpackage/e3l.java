package defpackage;

import android.content.SharedPreferences;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class e3l {
    public final String a;
    public final int b;
    public boolean c;
    public long d;
    public final /* synthetic */ h3l e;

    public e3l(h3l h3lVar, String str, long j) {
        Objects.requireNonNull(h3lVar);
        this.e = h3lVar;
        ual.m(str);
        this.a = str;
        this.b = (int) j;
    }

    public final long a() {
        if (!this.c) {
            this.c = true;
            this.d = this.e.e0().getLong(this.a, this.b);
        }
        return this.d;
    }

    public final void b(long j) {
        SharedPreferences.Editor editorEdit = this.e.e0().edit();
        editorEdit.putLong(this.a, j);
        editorEdit.apply();
        this.d = j;
    }
}

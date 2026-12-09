package defpackage;

import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
public final class ede implements pfe {
    public final Intent a;

    public ede(Intent intent) {
        this.a = intent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ede) && e77.i(this.a, ((ede) obj).a);
    }

    public final int hashCode() {
        Intent intent = this.a;
        if (intent == null) {
            return 0;
        }
        return intent.hashCode();
    }

    public final String toString() {
        return "HandleGoogleSignInResult(data=" + this.a + ")";
    }
}

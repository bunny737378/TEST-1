package defpackage;

import android.content.IntentSender;

/* JADX INFO: loaded from: classes2.dex */
public final class ki4 implements li4 {
    public final IntentSender a;

    public ki4(IntentSender intentSender) {
        this.a = intentSender;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ki4) && this.a.equals(((ki4) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "NeedsConsent(intentSender=" + this.a + ")";
    }
}

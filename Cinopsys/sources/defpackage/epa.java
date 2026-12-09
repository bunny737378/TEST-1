package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class epa {
    public static final dpa Companion = new dpa();
    public static final zj7[] b = {e77.H(ip7.t, new n9a((byte) 4))};
    public final List a;

    public /* synthetic */ epa(int i, List list) {
        if ((i & 1) == 0) {
            this.a = mp4.q;
        } else {
            this.a = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof epa) && e77.i(this.a, ((epa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return bvc.i("OnboardingConfig(heroPosters=", ")", this.a);
    }

    public epa() {
        this.a = mp4.q;
    }
}

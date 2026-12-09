package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class nkk extends okk {
    public int b;

    @Override // defpackage.okk
    public final String a() {
        return "com/google/android/libraries/phenotype/client/Phlogger".replace('/', '.');
    }

    @Override // defpackage.okk
    public final String b() {
        return "logInternal";
    }

    @Override // defpackage.okk
    public final int c() {
        return 44;
    }

    @Override // defpackage.okk
    public final String d() {
        return "Phlogger.java".substring("Phlogger.java".lastIndexOf(File.separatorChar) + 1);
    }

    @Override // defpackage.okk
    public final String e() {
        return "Phlogger.java";
    }

    public final boolean equals(Object obj) {
        return obj instanceof nkk;
    }

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        this.b = -1391114360;
        return -1391114360;
    }
}

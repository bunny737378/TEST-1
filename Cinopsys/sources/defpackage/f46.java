package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class f46 extends bw5 {

    @md7
    private int code;

    @md7
    private List<Object> details;

    @md7
    private List<a> errors;

    @md7
    private String message;

    public static class a extends bw5 {

        @md7
        private String domain;

        @md7
        private String location;

        @md7
        private String locationType;

        @md7
        private String message;

        @md7
        private String reason;

        @Override // defpackage.bw5, defpackage.yv5
        /* JADX INFO: renamed from: a */
        public final yv5 clone() {
            return (a) super.clone();
        }

        @Override // defpackage.bw5, defpackage.yv5
        public final void c(String str, Object obj) {
            super.c(str, obj);
        }

        @Override // defpackage.bw5, defpackage.yv5, java.util.AbstractMap
        public final Object clone() {
            return (a) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: d */
        public final bw5 clone() {
            return (a) super.clone();
        }

        @Override // defpackage.bw5
        /* JADX INFO: renamed from: f */
        public final bw5 c(String str, Object obj) {
            super.c(str, obj);
            return this;
        }

        public final String h() {
            return this.reason;
        }
    }

    static {
        mn3.h(a.class);
    }

    @Override // defpackage.bw5, defpackage.yv5
    /* JADX INFO: renamed from: a */
    public final yv5 clone() {
        return (f46) super.clone();
    }

    @Override // defpackage.bw5, defpackage.yv5
    public final void c(String str, Object obj) {
        super.c(str, obj);
    }

    @Override // defpackage.bw5, defpackage.yv5, java.util.AbstractMap
    public final Object clone() {
        return (f46) super.clone();
    }

    @Override // defpackage.bw5
    /* JADX INFO: renamed from: d */
    public final bw5 clone() {
        return (f46) super.clone();
    }

    @Override // defpackage.bw5
    /* JADX INFO: renamed from: f */
    public final bw5 c(String str, Object obj) {
        super.c(str, obj);
        return this;
    }

    public final List h() {
        return this.errors;
    }
}

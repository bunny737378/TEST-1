package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bb5 extends bw5 {

    @md7
    private List<va5> files;

    @md7
    private Boolean incompleteSearch;

    @md7
    private String kind;

    @md7
    private String nextPageToken;

    static {
        mn3.h(va5.class);
    }

    @Override // defpackage.bw5, defpackage.yv5
    /* JADX INFO: renamed from: a */
    public final yv5 clone() {
        return (bb5) super.clone();
    }

    @Override // defpackage.bw5, defpackage.yv5
    public final void c(String str, Object obj) {
        super.c(str, obj);
    }

    @Override // defpackage.bw5, defpackage.yv5, java.util.AbstractMap
    public final Object clone() {
        return (bb5) super.clone();
    }

    @Override // defpackage.bw5
    /* JADX INFO: renamed from: d */
    public final bw5 clone() {
        return (bb5) super.clone();
    }

    @Override // defpackage.bw5
    /* JADX INFO: renamed from: f */
    public final bw5 c(String str, Object obj) {
        super.c(str, obj);
        return this;
    }

    public final List h() {
        return this.files;
    }
}

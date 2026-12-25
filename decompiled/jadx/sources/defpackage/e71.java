package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-4cedd5c040ffa49462985981d7393336df3abdb31889bb05da1e7807083d95e4 */
/* loaded from: classes.dex */
public final class e71 {
    public final boolean a;
    public final Map b;

    public e71(Map map, boolean z) {
        this.a = true;
        this.b = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.Map] */
    public static e71 a(e71 e71Var, boolean z, HashMap hashMap, int i) {
        if ((i & 1) != 0) {
            z = e71Var.a;
        }
        HashMap hashMap2 = hashMap;
        if ((i & 2) != 0) {
            hashMap2 = e71Var.b;
        }
        e71Var.getClass();
        hashMap2.getClass();
        return new e71(hashMap2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e71)) {
            return false;
        }
        e71 e71Var = (e71) obj;
        return this.a == e71Var.a && e62.i(this.b, e71Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "EntitlementState(isPremium=" + this.a + ", temporaryUnlocks=" + this.b + ")";
    }

    public /* synthetic */ e71() {
        this(z51.a, false);
    }
}

package net.greenjab.nekomasfixed.registry.other.pot;

public record PotFaceMaterial(String id, int textColor, boolean hasSprites) {
    public boolean isBricks() {
        return this.id.equals("bricks");
    }
}
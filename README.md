# Astra Nautics

![Astra Nautics icon](src/main/resources/pack.png)

Minecraft 1.20.1 (Forge) Mod — 自分で宇宙船・宇宙戦艦を組み立てて、宇宙へ飛び立つMod。

![Space battleship concept art](assets/battleship.png)

## 最終目標

- **Create Aeronautics より軽い物理演算**で船を飛ばす（物理演算は1から自作。Create / Create Aeronautics は**使用しない**）
- 作った船で**宇宙へ行く**。宇宙船・宇宙戦艦が作れる
- 宇宙への移動は**シームレス**（ディメンションのロード画面を挟まない）
- 宇宙は**現実の形**にする（惑星の丸み・星空など）

## 現在の状態（v0.1.0）

読み込み確認用の土台です。Modが正しくロードされ、クリエイティブタブ「Astra Nautics」に船体ブロック4種が追加されます。

| ブロック | 説明 |
|---|---|
| 船体ブロック (`hull_block`) | 船の基本構造ブロック |
| 強化船体ブロック (`hull_reinforced`) | 大型戦艦向けの高耐久ブロック |
| エンジンブロック (`engine_block`) | 将来スラスター化予定（現在は発光のみ） |
| 船舶コアブロック (`core_block`) | 将来の船体組み立て/操縦の核 |

設定ファイル（`config/astra_nautics-common.toml`）に物理演算用の項目（`physicsTickRate`, `maxShipBlocks`）を用意済みです。

## ビルド（jar生成）

jarは **GitHub Actions** で自動ビルドされます。

1. このリポジトリにpushする（または Actions タブから手動実行）
2. Actions の実行が終わったら、Artifacts から `astra-nautics-<sha>` をダウンロード
3. 中の `astra_nautics-0.1.0.jar` を `mods/` フォルダに入れて起動

ローカルでビルドする場合（Java 17 が必要）:

```bash
./gradlew build
# → build/libs/astra_nautics-0.1.0.jar
```

開発用実行（`run/` にクライアントが立ち上がります）:

```bash
./gradlew runClient
```

## ロードマップ

- [x] v0.1.0: Mod土台・船体ブロック・jar自動ビルド
- [ ] 船体組み立てシステム（ブロックを船として認識）
- [ ] 軽量物理演算（自作。剛体シミュレーション）
- [ ] スラスター/推進
- [ ] シームレスな宇宙空間（ロード画面なし・現実の形）
- [ ] 戦艦パーツ（砲塔など）

## 開発環境

- Minecraft 1.20.1 / Forge 47.2.0 / Java 17
- Gradle 8.7 (wrapper)

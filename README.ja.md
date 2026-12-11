[English](README.md) · [Türkçe](README.tr.md) · [Deutsch](README.de.md) · [العربية](README.ar.md) · [Kurmancî](README.ku.md) · [Español](README.es.md) · [简体中文](README.zh-CN.md) · [日本語](README.ja.md)

# NextOrg

[ワークフローとアルゴリズム（英語）](docs/WORKFLOW.md)

英語が文書の正本かつ既定の言語です。翻訳でもコマンドやパスは変更しません。

> このページは英語の正本 README の概要です。コマンド、操作手順、その他の技術的な詳細は英語版にあります。 [詳細文書とリンク（英語）](README.md).

## 目的

NextLife の組織構造、組織単位、所属関係を扱う作業領域です。組織に属するだけで無制限のアクセス権は得られません。

## 範囲と境界

開発中の API は Java 21 と PostgreSQL を利用します。NextConfig から不足項目を読み込み、手動編集や削除マーカーは保持します。NextID のトークンには正しい利用先と機関の範囲が必要で、NextRole の明示的な役割が操作を制限します。ルーティング専用の読み取り権限は有効な階層情報だけを返し、管理権限を付与しません。

## 状況

機関 API は開発段階で実装されています。所属管理、管理画面、統合展開は未完了です。

## 関連リポジトリとモジュール

- [元の仕様](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextOrg/README.md)
- [計画と分析](https://github.com/human-centered-computing/nextroadmap/tree/main/NextOrg)
- [ローカライズ方針](https://github.com/human-centered-computing/.github/blob/main/POLICIES.md#10-multilingual-and-universal-design)
- [NextOrg](https://github.com/human-centered-computing/nextorg)
- [Framework リポジトリ一覧](https://github.com/human-centered-computing/nextlife-framework/blob/main/README.md)
- [NextID](https://github.com/human-centered-computing/nextid)
- [Framework specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextID/README.md)
- [NextRole](https://github.com/human-centered-computing/nextrole)
- [Framework specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextRole/README.md)
- [NextPerson](https://github.com/human-centered-computing/next-person)
- [Framework specification](https://github.com/human-centered-computing/nextlife-framework/blob/main/NextPerson/README.md)
- [Core catalog](https://github.com/human-centered-computing/nextlife-framework/blob/main/Core/README.md)
- [existing NextOrg app workspace](https://github.com/muratdelen/NextLife/tree/main/apps/NextOrg)
